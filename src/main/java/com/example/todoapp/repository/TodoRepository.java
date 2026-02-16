package com.example.todoapp.repository;

import com.example.todoapp.model.TodoModel;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TodoRepository extends MongoRepository<TodoModel, String> {
}
