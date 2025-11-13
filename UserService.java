package service;

import model.User;
import repository.UserRepository;
import validator.UserValidator;

import java.sql.SQLException;
import java.util.*;

public class UserService {

    private final UserRepository userRepository;
    private final UserValidator userValidator;

    public UserService(UserRepository userRepository, UserValidator userValidator) {
        this.userRepository = userRepository;
        this.userValidator = userValidator;
    }
    public boolean register(User creator, User newUser) throws SQLException {
        userValidator.validateNewUser(newUser);

        String hash = userValidator.hashPassword(newUser.getPasswordHash());
        newUser.setPasswordHash(hash);

        if (newUser.getRole() == null || newUser.getRole().isBlank()) {
            newUser.setRole("USER");
        }
        
        if (creator != null && creator.getOrganizationId() != null) {
            newUser.setOrganizationId(creator.getOrganizationId());
            newUser.setCreatedBy(creator.getUserId());
        }

        return userRepository.createUser(newUser);
    }

    public Optional<User> login(String email, String plainPassword) throws SQLException {
        userValidator.validateLoginFields(email, plainPassword);
        String hashed = userValidator.hashPassword(plainPassword);
        return userRepository.login(email, hashed);
    }

    public Optional<User> findByEmail(String email) throws SQLException {
        return userRepository.findByEmail(email);
    }

    public List<User> listAllUsers(User requester) throws SQLException {
        if (requester.getRole().equalsIgnoreCase("GLOBAL_ADMIN")) {
            return userRepository.findAll();
        } 
        else if (requester.getRole().equalsIgnoreCase("ADMIN")) {
            return userRepository.findByOrganization(requester.getOrganizationId());
        } 
        else {
            throw new IllegalArgumentException("Unauthorized access");
        }
    }
   
}
