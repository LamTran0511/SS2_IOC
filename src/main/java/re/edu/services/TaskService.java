package re.edu.services;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import re.edu.models.Task;
import re.edu.models.User;
import re.edu.repositories.TaskRepository;

import java.util.List;

@Service
public class TaskService {
    private final TaskRepository taskRepository;
    private final UserService userService;

    @Autowired
    public TaskService(TaskRepository taskRepository, UserService userService) {
        this.taskRepository = taskRepository;
        this.userService = userService;
    }

    public List<Task> findAllTasks() {
        return taskRepository.findAll();
    }

    public List<Task> findByString(String keyword) {
        return taskRepository.findByString(keyword);
    }

    public Task createData(Task newTask) {
        String UserId = newTask.getAssignedTo();
        if (userService.findByID(UserId) == null) {
            return null;
        }
        return taskRepository.createData(newTask);
    }
}
