package com.devakw.todo.service;

import com.devakw.todo.dto.TaskRequestDTO;
import com.devakw.todo.dto.TaskResponseDTO;
import com.devakw.todo.entity.Task;
import com.devakw.todo.event.TaskCreatedEvent;
import com.devakw.todo.exception.TaskNotFoundException;
import com.devakw.todo.mapper.TaskMapper;
import com.devakw.todo.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskRepository taskRepository;
    private final TaskMapper taskMapper;
    private final ApplicationEventPublisher eventPublisher;

    // add a new task
    @Transactional
    public TaskResponseDTO createTask(TaskRequestDTO taskRequestDTO) {
        Task task = taskMapper.toEntity(taskRequestDTO);
        Task savedTask = taskRepository.save(task);
        // publish an event after task creation
        eventPublisher.publishEvent(new TaskCreatedEvent(savedTask));
        return taskMapper.toDTO(savedTask);
    }

    // Get all tasks
    @Transactional(readOnly = true)
    public List<TaskResponseDTO> getAllTasks() {
        return taskRepository.findAll().stream()
            .map(taskMapper::toDTO)
            .collect(Collectors.toList()
        );
    }

    // update a task
    @Transactional
    public TaskResponseDTO updateTask(Long id, TaskRequestDTO taskRequestDTO) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id)
        );
        taskMapper.updateTaskFromDTO(taskRequestDTO, task);
        Task updatedTask = taskRepository.save(task);
        return taskMapper.toDTO(updatedTask);
    }

    // delete a task
    @Transactional
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
}
