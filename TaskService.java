package service;

import model.Task;
import model.User;
import repository.TaskRepository;
import validator.TaskValidator;

import java.sql.SQLException;
import java.util.List;

public class TaskService {

    private TaskRepository taskRepo;
    private TaskValidator validator;

    public TaskService(TaskRepository tr,TaskValidator v) {
        this.taskRepo = tr;
        this.validator = v;
    }

    public boolean create(Task task) throws SQLException {
        validator.validate(task);
        return taskRepo.create(task);
    }

    public List<Task> listByProject(int projectId) throws SQLException {
        return taskRepo.findByProject(projectId);
    }

    public Task findById(int taskId) throws SQLException {
        List<Task> tasks = taskRepo.findByProject(taskId);
        for (Task t : tasks) {
            if (t.getTaskId() == taskId) {
            	return t;
            }
        }
        return null;
    }

    public boolean update(Task task) throws SQLException {
        validator.validate(task);
        return taskRepo.update(task);
    }

    public boolean delete(Task task) throws SQLException {
        return taskRepo.deleteById(task.getTaskId());
    }

    public boolean assignUser(Task task, User user) throws SQLException {
        return taskRepo.assignUser(task.getTaskId(), user.getUserId());
    }

    public boolean removeAssignee(Task task, User user) throws SQLException {
        return taskRepo.removeAssignee(task.getTaskId(), user.getUserId());
    }
}
