package com.bryandev.todo.controller;

import com.bryandev.todo.api.TodoApi;
import com.bryandev.todo.model.Todo;
import com.bryandev.todo.model.TodoRequest;
import com.bryandev.todo.model.TodoResponse;
import com.bryandev.todo.service.TodoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1")
public class TodoController implements TodoApi {
    private final TodoService todoService;

    @Override
    public Mono<ResponseEntity<Todo>> createTodo(Mono<TodoRequest> todoRequest, ServerWebExchange exchange) {
        return todoRequest.flatMap(todoService::createTodo)
                .map(todo -> ResponseEntity.status(HttpStatus.CREATED).body(todo));
    }

    @Override
    public Mono<ResponseEntity<Void>> deleteTodo(Integer todoId, ServerWebExchange exchange) {
        return todoService.deleteTodo(todoId)
                .then(Mono.just(ResponseEntity.status(HttpStatus.NO_CONTENT).build()));
    }

    @Override
    public Mono<ResponseEntity<TodoResponse>> retrieveTodo(String filter, String sort, Integer limit, Integer offset, ServerWebExchange exchange) {
        return todoService.getTodos(filter, sort, limit, offset)
                .map(ResponseEntity::ok);
    }

    @Override
    public Mono<ResponseEntity<Todo>> updateTodo(Integer todoId, Mono<TodoRequest> todoRequest, ServerWebExchange exchange) {
        return todoRequest.flatMap(updateRequest -> todoService.updateTodo(todoId, updateRequest))
                .map(todo -> ResponseEntity.status(HttpStatus.OK).body(todo));
    }
}
