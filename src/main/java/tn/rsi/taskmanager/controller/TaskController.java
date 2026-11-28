package tn.rsi.taskmanager.controller;

import tn.rsi.taskmanager.model.Task;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final Map<Long, Task> tasks = new HashMap<>();
    private final AtomicLong counter = new AtomicLong();

    @GetMapping
    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks.values());
    }

    @GetMapping("/{id}")
    public Task getTask(@PathVariable Long id) {
        return tasks.get(id);
    }

    @PostMapping
    public Task addTask(@RequestBody Task task) {
        Long id = counter.incrementAndGet();
        task.setId(id);
        tasks.put(id, task);
        return task;
    }

    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @RequestBody Task task) {
        if (!tasks.containsKey(id)) {
            return null;
        }
        task.setId(id);
        tasks.put(id, task);
        return task;
    }

    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable Long id) {
        if (tasks.remove(id) == null) {
            return "Task not found";
        }
        return "Task deleted successfully";
    }
}
