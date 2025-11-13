package service;

import java.sql.SQLException;
import java.util.List;

import model.Organization;
import model.User;
import repository.OrganizationRepository;
import repository.RegistrationRepository;

public class RegistrationService {
    
    private RegistrationRepository registrationRepository;
    private OrganizationRepository organizationRepository;

    public RegistrationService() throws SQLException {
        this.registrationRepository = new RegistrationRepository();
        this.organizationRepository = new OrganizationRepository();
    }
    public boolean register(User user, String orgName) throws SQLException {
        if (orgName != null && !orgName.isBlank()) {
        	List<Organization> orgList = organizationRepository.findAll();
        
            boolean found = false;
            for (Organization org : orgList) {
                if (org.getName().equalsIgnoreCase(orgName)) {
                    user.setOrganizationId(org.getId());
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Organization not found. Please check the name.");
                return false;
            }
        }
        return registrationRepository.register(user);
    }
}
