package com.example.todoapp.service;


import com.example.todoapp.exception.ResourceNotFoundException;
import com.example.todoapp.model.Task;
import com.example.todoapp.repository.TaskRepository;
import org.springframework.stereotype.Service;


import java.util.List;


@Service
public class TaskService {


    private final TaskRepository repo;


    public TaskService(TaskRepository repo) {
        this.repo = repo;
    }


    public Task createTask(Task task) {
        return repo.save(task);
    }


    public List<Task> getAllTasks() {
        return repo.findAll();
    }


    public Task getTask(Long id) {
        return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Task not found"));
    }


    public Task updateTask(Long id, Task updated) {
        Task t = getTask(id);
        t.setTitle(updated.getTitle());
        t.setDescription(updated.getDescription());
        t.setCompleted(updated.isCompleted());
        return repo.save(t);
    }


    public void deleteTask(Long id) {
        Task t = getTask(id);
        repo.delete(t);
    }


    public List<Task> getByCompleted(boolean completed) {
        return repo.findByCompleted(completed);
    }
}