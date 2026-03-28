package re.edu.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import re.edu.models.Task;
import re.edu.services.TaskService;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    private final TaskService taskService;

    @Autowired
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public ResponseEntity<?> getTasks() {
        List<Task> tasks = taskService.findAllTasks();
        if (tasks.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return new ResponseEntity<>(tasks, HttpStatus.OK);
    };

    @GetMapping("/search-task")
    public ResponseEntity<?> searchTask(@RequestParam String keyword) {
        List<Task> tasks = taskService.findByString(keyword);
        if (tasks.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return new ResponseEntity<>(tasks, HttpStatus.OK);
    }

    @GetMapping("/creat-task")
    public ResponseEntity<?> createTask(@RequestParam Task newTask) {
        Task createTask = taskService.createData(newTask);
        if (createTask == null) {
            return ResponseEntity.notFound().build();
        }
        return new ResponseEntity<>(createTask, HttpStatus.CREATED);
    }
}
