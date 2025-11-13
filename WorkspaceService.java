package service;

import model.WorkSpace;
import model.User;
import repository.WorkspaceRepository;
import validator.WorkspaceValidator;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class WorkspaceService {

    private final WorkspaceRepository workspaceRepository;
    private final WorkspaceValidator workspaceValidator;

    public WorkspaceService(WorkspaceRepository repo, WorkspaceValidator validator) {
        this.workspaceRepository = repo;
        this.workspaceValidator = validator;
    }

    public boolean createWorkspace(User owner, String name) throws SQLException {
        workspaceValidator.validateName(name);

        WorkSpace ws = new WorkSpace();
        ws.setOwnerId(owner.getUserId());
        ws.setName(name);

        return workspaceRepository.createWorkspace(ws);
    }

    public List<WorkSpace> listOwnedWorkspaces(User owner) throws SQLException {
        return workspaceRepository.findByOwner(owner.getUserId());
    }

    public boolean addMember(User requester, int workspaceId, int userIdToAdd, String role) throws SQLException {
        WorkSpace ws = workspaceRepository.findById(workspaceId).orElseThrow(() -> new IllegalArgumentException("Workspace not found"));

        if (ws.getOwnerId() != requester.getUserId()) {
            throw new SecurityException("Only owner can add members");
        }
        workspaceValidator.validateRole(role);

        return workspaceRepository.addMember(workspaceId, userIdToAdd, role);
    }
    
    public Optional<WorkSpace> findByName(User owner, String name) throws SQLException {
        return workspaceRepository.findByName(owner.getUserId(), name);
    }

    public boolean removeMember(User requester, int workspaceId, int userIdToRemove) throws SQLException {

        WorkSpace ws = workspaceRepository.findById(workspaceId)
                .orElseThrow(() -> new IllegalArgumentException("Workspace not found"));

        if (ws.getOwnerId() != requester.getUserId()) {
            throw new SecurityException("Only owner can remove members");
        }
        return workspaceRepository.removeMember(workspaceId, userIdToRemove);
    }
    
    public boolean delete(String name) throws SQLException {
        return workspaceRepository.delete(name);
    }

}
