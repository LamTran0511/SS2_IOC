package re.edu.repositories;

import org.springframework.stereotype.Repository;
import re.edu.models.Task;
import re.edu.models.User;

import java.util.ArrayList;
import java.util.List;
@Repository
public class TaskRepository {
    private final List<Task> tasks = new ArrayList<>();

    public TaskRepository() {
        tasks.add(new Task("001", "Write report", "Write weekly report", "HIGH", "1L"));
        tasks.add(new Task("02", "Fix bug", "Fix login bug", "MEDIUM", "2L"));
        tasks.add(new Task("03", "Test API", "Test user APIs", "LOW", "3L"));
        tasks.add(new Task("04", "Deploy app", "Deploy to server", "HIGH", "1L"));
        tasks.add(new Task("05", "Design UI", "Create dashboard UI", "MEDIUM", "2L"));
        tasks.add(new Task("06", "Update docs", "Update project docs", "LOW", "3L"));
        tasks.add(new Task("07", "Code review", "Review merge requests", "HIGH", "1L"));
        tasks.add(new Task("08", "Meeting", "Team planning meeting", "MEDIUM", "2L"));
        tasks.add(new Task("09", "Database backup", "Backup production DB", "HIGH", "3L"));
        tasks.add(new Task("10", "Refactor service", "Refactor task service layer", "LOW", "2L"));
    }

    public List<Task> findAll() {
        return tasks;
    }

    public Task findbyID(String id) { return null; }

    public List<Task> findByString(String keyword) {
        return tasks.stream()
                .filter(t->t.getTitle() != null &&
                        t.getTitle().toLowerCase().contains(keyword.toLowerCase()))
                .toList();
    }

    public Task createData(Task newTask) {
        tasks.add(newTask);
        return newTask;
    }
}
