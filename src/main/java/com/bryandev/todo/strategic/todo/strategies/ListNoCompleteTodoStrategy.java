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
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class ListNoCompleteTodoStrategy implements TodoStrategy {

    private final TodoRepository todoRepository;
    private final TodoMapper todoMapper;

    @Override
    public Mono<TodoResponse> retrieveTodo(Map<String, String> values, Integer limit, Integer offset, String sort) {
        log.info("INICIO DE ListNoCompleteTodoStrategy ");
        String searchTerm = values.get(TodoFilterEnum.TODO_FILTER.getCode());
        return todoRepository.getTodosNotCompleted(searchTerm).collectList()
                .map(todoMapper::toListTodo)
                .map(todos -> TodoResponse.builder()
                        .result(true)
                        .data(todos)
                        .timestamp(OffsetDateTime.now())
                        .build());
    }
}
