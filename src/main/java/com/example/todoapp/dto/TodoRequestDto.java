package com.example.todoapp.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TodoRequestDto {

    @NotBlank(message = "Title cannot be blank")
    private String title;

    private String description;

    private boolean completed;
}
