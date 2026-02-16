package com.example.todoapp.service;

import com.example.todoapp.dto.TodoRequestDto;
import com.example.todoapp.dto.TodoResponseDto;
import com.example.todoapp.model.TodoModel;
import com.example.todoapp.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {

    private final TodoRepository repository;

    public TodoService(TodoRepository repository) {
        this.repository = repository;
    }

    // CREATE
    public TodoResponseDto addTodo(TodoRequestDto dto) {

        TodoModel todo = new TodoModel();
        todo.setTitle(dto.getTitle());
        todo.setDescription(dto.getDescription());
        todo.setCompleted(dto.isCompleted());

        TodoModel saved = repository.save(todo);

        return new TodoResponseDto(
                saved.getId(),
                saved.getTitle(),
                saved.getDescription(),
                saved.isCompleted()
        );
    }

    // READ ALL
    public List<TodoResponseDto> getAllTodos() {
        return repository.findAll()
                .stream()
                .map(t -> new TodoResponseDto(
                        t.getId(),
                        t.getTitle(),
                        t.getDescription(),
                        t.isCompleted()
                ))
                .toList();
    }

    // UPDATE (FULL UPDATE)
    public TodoResponseDto updateTodo(String id, TodoRequestDto dto) {

        TodoModel existingTodo = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found"));

        existingTodo.setTitle(dto.getTitle());
        existingTodo.setDescription(dto.getDescription());
        existingTodo.setCompleted(dto.isCompleted());

        TodoModel updated = repository.save(existingTodo);

        return new TodoResponseDto(
                updated.getId(),
                updated.getTitle(),
                updated.getDescription(),
                updated.isCompleted()
        );
    }

    // DELETE
    public TodoResponseDto deleteById(String id) {

        TodoModel existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found"));

        repository.deleteById(id);

        return new TodoResponseDto(
                existing.getId(),
                existing.getTitle(),
                existing.getDescription(),
                existing.isCompleted()
        );
    }

    // PATCH (PARTIAL UPDATE)
    public TodoResponseDto patchTodo(String id, TodoRequestDto dto) {

        TodoModel existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found"));

        if (dto.getTitle() != null && !dto.getTitle().isBlank()) {
            existing.setTitle(dto.getTitle());
        }

        if (dto.getDescription() != null && !dto.getDescription().isBlank()) {
            existing.setDescription(dto.getDescription());
        }

        existing.setCompleted(dto.isCompleted());

        TodoModel patched = repository.save(existing);

        return new TodoResponseDto(
                patched.getId(),
                patched.getTitle(),
                patched.getDescription(),
                patched.isCompleted()
        );
    }
}
