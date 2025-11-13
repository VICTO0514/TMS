package service;

import model.Project;
import model.User;
import repository.ProjectRepository;
import repository.WorkspaceRepository;
import validator.ProjectValidator;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class ProjectService {

    private final ProjectRepository projectRepository;
    private final WorkspaceRepository workspaceRepository;
    private final ProjectValidator projectValidator;

    public ProjectService(ProjectRepository projectRepository,WorkspaceRepository workspaceRepository,ProjectValidator projectValidator) {
        this.projectRepository = projectRepository;
        this.workspaceRepository = workspaceRepository;
        this.projectValidator = projectValidator;
    }

    public boolean createProject(User requester, int workspaceId, String name) throws SQLException {
        var wsOpt = workspaceRepository.findById(workspaceId);
        if (wsOpt.isEmpty())
            throw new IllegalArgumentException("Workspace not found");

        var ws = wsOpt.get();
        if (ws.getOwnerId() != requester.getUserId())
            throw new SecurityException("Only workspace owner can create projects");

        projectValidator.validateName(name);

        Project p = new Project();
        p.setWorkspaceId(workspaceId);
        p.setName(name);

        return projectRepository.createProject(p);
    }

    public List<Project> listByWorkspace(int workspaceId) throws SQLException {
        return projectRepository.findByWorkspace(workspaceId);
    }

    public Optional<Project> searchByName(String name) throws SQLException {
        return projectRepository.findByName(name);
    }
    
    public boolean delete(String name) throws SQLException {
        return projectRepository.delete(name);
    }

}