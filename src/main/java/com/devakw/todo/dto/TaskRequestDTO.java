package com.devakw.todo.dto;

import com.devakw.todo.enums.TaskPriority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record TaskRequestDTO(
        @NotBlank String title,
        String description,
        @NotNull TaskPriority priority,
        LocalDateTime dueDate
) {}