package com.devakw.todo.dto;

import com.devakw.todo.enums.TaskPriority;
import java.time.LocalDateTime;

public record TaskResponseDTO(
        Long id,
        String title,
        String description,
        TaskPriority priority,
        LocalDateTime dueDate,
        boolean completed
) {}