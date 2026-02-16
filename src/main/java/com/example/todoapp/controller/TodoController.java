package com.example.todoapp.controller;

import com.example.todoapp.dto.TodoRequestDto;
import com.example.todoapp.dto.TodoResponseDto;
import com.example.todoapp.service.TodoService;
import com.example.todoapp.util.JwtUtil;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/todos")
public class TodoController {

    private final TodoService service;
    private final JwtUtil jwtUtil;

    public TodoController(TodoService service, JwtUtil jwtUtil) {
        this.service = service;
        this.jwtUtil = jwtUtil;
    }

    private void checkToken(String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new RuntimeException("Invalid token");
        }

        String token = authHeader.substring(7);
        jwtUtil.validateTokenAndGetEmail(token);
    }

    // CREATE TODO
    @PostMapping
    public TodoResponseDto addTodo(
            @RequestHeader("Authorization") String authHeader,
            @Valid @RequestBody TodoRequestDto dto
    ) {
        checkToken(authHeader);
        return service.addTodo(dto);
    }

    // GET ALL TODOS
    @GetMapping
    public List<TodoResponseDto> getTodos(
            @RequestHeader("Authorization") String authHeader
    ) {
        checkToken(authHeader);
        return service.getAllTodos();
    }

    // UPDATE TODO (FULL UPDATE)
    @PutMapping("/{id}")
    public TodoResponseDto updateTodo(
            @RequestHeader("Authorization") String authHeader,
            @PathVariable String id,
            @RequestBody TodoRequestDto dto
    ) {
        checkToken(authHeader);
        return service.updateTodo(id, dto);
    }

    // PATCH TODO (PARTIAL UPDATE)
    @PatchMapping("/{id}")
    public TodoResponseDto patchTodo(
            @RequestHeader("Authorization") String authHeader,
            @PathVariable String id,
            @RequestBody TodoRequestDto dto
    ) {
        checkToken(authHeader);
        return service.patchTodo(id, dto);
    }

    // DELETE TODO
    @DeleteMapping("/{id}")
    public TodoResponseDto deleteTodo(
            @RequestHeader("Authorization") String authHeader,
            @PathVariable String id
    ) {
        checkToken(authHeader);
        return service.deleteById(id);
    }
}
