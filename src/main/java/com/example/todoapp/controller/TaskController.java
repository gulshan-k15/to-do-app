package com.example.todoapp.controller;

import com.example.todoapp.dto.TaskDTO;
import com.example.todoapp.model.Task;
import com.example.todoapp.service.TaskMapper;
import com.example.todoapp.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @GetMapping
    public List<TaskDTO> list(@RequestParam(value = "completed", required = false) Boolean completed) {
        List<Task> tasks = (completed == null) ? service.getAllTasks() : service.getByCompleted(completed);
        return tasks.stream().map(TaskMapper::toDto).collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public TaskDTO get(@PathVariable Long id) {
        Task t = service.getTask(id);
        return TaskMapper.toDto(t);
    }

    @PostMapping
    public ResponseEntity<TaskDTO> create(@Valid @RequestBody TaskDTO dto) {
        // map dto -> entity
        Task toSave = TaskMapper.toEntity(dto);
        Task created = service.createTask(toSave);
        TaskDTO out = TaskMapper.toDto(created);
        return ResponseEntity.created(URI.create("/api/tasks/" + out.getId())).body(out);
    }

    @PutMapping("/{id}")
    public TaskDTO update(@PathVariable Long id, @Valid @RequestBody TaskDTO dto) {
        // fetch existing, apply changes, save
        Task existing = service.getTask(id);
        TaskMapper.updateEntity(existing, dto);
        Task saved = service.updateTask(id, existing); // your existing updateTask accepts (id, Task)
        return TaskMapper.toDto(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        service.deleteTask(id);
        return ResponseEntity.noContent().build();
    }
}
