package service;

import model.Organization;
import repository.OrganizationRepository;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class OrganizationService {

    private final OrganizationRepository organizationRepository;

    public OrganizationService(OrganizationRepository organizationRepository) {
        this.organizationRepository = organizationRepository;
    }

    public boolean createOrganization(Organization org) throws SQLException {
        Optional<Organization> existing = organizationRepository.findByName(org.getName());
        if (existing.isPresent()) {
            System.out.println("Organization already exists with this name.");
            return false;
        }
        return organizationRepository.create(org);
    }

    public boolean updateOrganization(String name, String newDescription) throws SQLException {
        Optional<Organization> existing = organizationRepository.findByName(name);
        if (existing.isEmpty()) {
            System.out.println("No organization found with name: " + name);
            return false;
        }
        return organizationRepository.update(name, newDescription);
    }

    public boolean deleteOrganization(String name) throws SQLException {
        Optional<Organization> existing = organizationRepository.findByName(name);
        if (existing.isEmpty()) {
            System.out.println("No organization found with name: " + name);
            return false;
        }
        return organizationRepository.delete(name);
    }

    public List<Organization> listOrganizations() throws SQLException {
        return organizationRepository.findAll();
    }

    public Optional<Organization> findByName(String name) throws SQLException {
        return organizationRepository.findByName(name);
    }

    public int getOrganizationIdByNameOrEmail(String input) throws SQLException {
        return organizationRepository.getOrganizationIdByNameOrEmail(input);
    }
}
