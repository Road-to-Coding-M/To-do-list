package com.example.todo.service;

import com.example.todo.dto.TodoDTO;
import com.example.todo.mapper.TodoMapper;
import com.example.todo.model.Todo;
import com.example.todo.repository.TodoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class TodoService {
    private final TodoRepository repo;
    private final TodoMapper mapper;

    public TodoService(TodoRepository repo, TodoMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    public List<TodoDTO> findAll() {
        return mapper.toDtoList(repo.findAll());
    }

    public Optional<Todo> findById(Long id) {
        return repo.findById(id);
    }

    @Transactional
    public Todo saveFromDto(TodoDTO dto) {
        if (dto.getId() == null) {
            // Create new
            Todo newTodo = mapper.toEntity(dto);
            return repo.save(newTodo);
        } else {
            // Update existing
            Todo existingTodo = repo.findById(dto.getId()).orElseThrow(() -> new RuntimeException("Todo not found"));
            mapper.updateEntityFromDto(dto, existingTodo);
            return repo.save(existingTodo);
        }
    }

    @Transactional
    public boolean delete(Long id) {
        if (!repo.existsById(id)) {
            return false;
        }
        repo.deleteById(id);
        return true;
    }

    @Transactional
    public void toggleCompleted(Long id) {
        Todo t = repo.findById(id).orElseThrow();
        t.setCompleted(!t.isCompleted());
        repo.save(t);
    }
}
