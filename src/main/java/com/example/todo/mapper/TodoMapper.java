package com.example.todo.mapper;

import com.example.todo.dto.TodoDTO;
import com.example.todo.model.Todo;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TodoMapper {

    TodoMapper INSTANCE = Mappers.getMapper(TodoMapper.class);

    Todo toEntity(TodoDTO todoDTO);

    TodoDTO toDto(Todo todo);

    List<TodoDTO> toDtoList(List<Todo> todos);

    void updateEntityFromDto(TodoDTO dto, @MappingTarget Todo entity);
}
