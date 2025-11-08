package com.example.todoapp.service;

import com.example.todoapp.dto.TaskDTO;
import com.example.todoapp.model.Task;

import java.time.LocalDateTime;

public class TaskMapper {

    public static TaskDTO toDto(Task task) {
        if (task == null) return null;
        TaskDTO dto = new TaskDTO();
        dto.setId(task.getId());
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setCompleted(task.isCompleted());
        dto.setCreatedAt(task.getCreatedAt());
        return dto;
    }

    public static Task toEntity(TaskDTO dto) {
        if (dto == null) return null;
        Task t = new Task();
        // Do NOT set id when creating new entity unless present
        if (dto.getId() != null) t.setId(dto.getId());
        t.setTitle(dto.getTitle());
        t.setDescription(dto.getDescription());
        t.setCompleted(dto.getCompleted() != null ? dto.getCompleted() : false);
        // keep createdAt default if null
        if (dto.getCreatedAt() != null) t.setCreatedAt(dto.getCreatedAt());
        else t.setCreatedAt(LocalDateTime.now());
        return t;
    }

    // copy update into existing
    public static void updateEntity(Task existing, TaskDTO dto) {
        if (dto.getTitle() != null) existing.setTitle(dto.getTitle());
        existing.setDescription(dto.getDescription());
        if (dto.getCompleted() != null) existing.setCompleted(dto.getCompleted());
    }
}
