package com.devakw.todo.mapper;

import com.devakw.todo.dto.TaskRequestDTO;
import com.devakw.todo.dto.TaskResponseDTO;
import com.devakw.todo.entity.Task;
import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TaskMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "completed", ignore = true)
    Task toEntity(TaskRequestDTO taskRequestDTO);

    TaskResponseDTO toDTO(Task task);

    @Mapping(target = "id", ignore = true)
    void updateTaskFromDTO(TaskRequestDTO taskRequestDTO, @MappingTarget Task task);
}
