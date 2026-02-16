package com.example.todoapp.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "todos")   // changed collection name

public class TodoModel {

    @Id
    private String id;

    private String title;        // what the todo is
    private String description;  // optional details
    private boolean completed;   // status
}
