package com.example.todoapp.dto;

public record TodoResponseDto(
        String id,
        String title,
        String description,
        boolean completed
) {
}
