package com.bryandev.todo.repository;

import com.bryandev.todo.model.entities.TodoEntity;
import org.springframework.data.r2dbc.repository.R2dbcRepository;

public interface TodoRepository extends R2dbcRepository<TodoEntity,Integer> {

}
