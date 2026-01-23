package com.bryandev.todo.strategic.todo;

import com.bryandev.todo.model.TodoResponse;
import reactor.core.publisher.Mono;

import java.util.Map;

public interface TodoStrategy {
    Mono<TodoResponse> retrieveTodo(Map<String,String> values,Integer limit,Integer offset,String sort);
}
