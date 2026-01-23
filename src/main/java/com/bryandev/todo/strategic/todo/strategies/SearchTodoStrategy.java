package com.bryandev.todo.strategic.todo.strategies;

import com.bryandev.todo.model.TodoResponse;
import com.bryandev.todo.strategic.todo.TodoStrategy;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class SearchTodoStrategy implements TodoStrategy {
    @Override
    public Mono<TodoResponse> retrieveTodo(Map<String, String> values, Integer limit, Integer offset, String sort) {
        return null;
    }
}
