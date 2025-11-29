package com.example.todo.mapper;

import com.example.todo.dto.TodoDTO;
import com.example.todo.model.Todo;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-27T01:39:18+0800",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.44.0.v20251118-1623, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class TodoMapperImpl implements TodoMapper {

    @Override
    public Todo toEntity(TodoDTO todoDTO) {
        if ( todoDTO == null ) {
            return null;
        }

        Todo todo = new Todo();

        todo.setId( todoDTO.getId() );
        todo.setTitle( todoDTO.getTitle() );
        todo.setDescription( todoDTO.getDescription() );
        todo.setDueDate( todoDTO.getDueDate() );
        todo.setCompleted( todoDTO.isCompleted() );

        return todo;
    }

    @Override
    public TodoDTO toDto(Todo todo) {
        if ( todo == null ) {
            return null;
        }

        TodoDTO todoDTO = new TodoDTO();

        todoDTO.setId( todo.getId() );
        todoDTO.setTitle( todo.getTitle() );
        todoDTO.setDescription( todo.getDescription() );
        todoDTO.setDueDate( todo.getDueDate() );
        todoDTO.setCompleted( todo.isCompleted() );

        return todoDTO;
    }

    @Override
    public List<TodoDTO> toDtoList(List<Todo> todos) {
        if ( todos == null ) {
            return null;
        }

        List<TodoDTO> list = new ArrayList<TodoDTO>( todos.size() );
        for ( Todo todo : todos ) {
            list.add( toDto( todo ) );
        }

        return list;
    }

    @Override
    public void updateEntityFromDto(TodoDTO dto, Todo entity) {
        if ( dto == null ) {
            return;
        }

        entity.setId( dto.getId() );
        entity.setTitle( dto.getTitle() );
        entity.setDescription( dto.getDescription() );
        entity.setDueDate( dto.getDueDate() );
        entity.setCompleted( dto.isCompleted() );
    }
}
