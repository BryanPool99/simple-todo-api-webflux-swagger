package com.bryandev.todo.strategic.todo.strategies;

import com.bryandev.todo.mapper.TodoMapper;
import com.bryandev.todo.model.TodoResponse;
import com.bryandev.todo.repository.TodoRepository;
import com.bryandev.todo.strategic.todo.TodoStrategy;
import com.bryandev.todo.util.enums.TodoFilterEnum;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class GetByIdTodoStrategy implements TodoStrategy {

    private final TodoRepository todoRepository;
    private final TodoMapper todoMapper;

    @Override
    public Mono<TodoResponse> retrieveTodo(Map<String, String> values, Integer limit, Integer offset, String sort) {
        log.info("Inicio de GetByIdTodoStrategy con parametros:{}", values);
        Integer todoId = Integer.parseInt(values.get(TodoFilterEnum.TODO_ID.getCode()));
        log.info("VALOR DEL todoId es: {}", todoId);
        return todoRepository.getTodoEntityByTodoId(todoId)
                .map(todoMapper::todoToTodoEntity)
                .map(todo -> TodoResponse.builder()
                        .result(true)
                        .data(List.of(todo))
                        .timestamp(OffsetDateTime.now())
                        .build())
                .switchIfEmpty(Mono.just(TodoResponse.builder()
                        .result(false)
                        .data(List.of())
                        .timestamp(OffsetDateTime.now())
                        .build()));
    }
}
