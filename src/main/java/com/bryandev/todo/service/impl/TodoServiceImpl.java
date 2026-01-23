package com.bryandev.todo.service.impl;

import com.bryandev.todo.mapper.TodoMapper;
import com.bryandev.todo.model.Todo;
import com.bryandev.todo.model.TodoRequest;
import com.bryandev.todo.model.TodoResponse;
import com.bryandev.todo.model.entities.TodoEntity;
import com.bryandev.todo.repository.TodoRepository;
import com.bryandev.todo.service.TodoService;
import com.bryandev.todo.strategic.todo.TodoStrategyFactory;
import com.bryandev.todo.util.Util;
import com.bryandev.todo.util.enums.TodoFilterEnum;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.reactive.TransactionalOperator;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class TodoServiceImpl implements TodoService {

    private final TodoRepository todoRepository;
    private final TodoMapper todoMapper;

    private final TodoStrategyFactory todoStrategyFactory;

    private final TransactionalOperator transactionalOperator;

    @Override
    public Mono<TodoResponse> getTodos(String filter, String sort, Integer limit, Integer offset) {
        log.info("Inicio del método getTodos con parametro:{}", filter);
        Map<String, String> values = Util.parseStringToMap(filter);
        String retrieveType = values.get(TodoFilterEnum.TODO_RETRIVE_TYPE.getCode());
        return todoStrategyFactory.getStrategy(retrieveType)
                .retrieveTodo(values,limit,offset,sort)
                .doOnError(error -> log.error("Error in getTodos: {}", error.getMessage()))
                .doOnSuccess(value -> log.info("End of getTodos"));
    }

    @Override
    public Mono<Todo> createTodo(TodoRequest todoRequest) {
        log.info("Inicio de método createTodo");
        var newTodo = TodoEntity.builder()
                .task(todoRequest.getTask())
                .isCompleted(todoRequest.getIsCompleted())
                .createdAt(LocalDateTime.now())
                .build();
        return todoRepository.save(newTodo)
                .map(todoMapper::todoToTodoEntity)
                .as(transactionalOperator::transactional)
                .doOnError(throwable ->
                        log.error("Error en método createTodo {}", throwable.getMessage()))
                .doOnSuccess((user) ->
                        log.info("Fin del método createTodo"));
    }

    @Override
    public Mono<Todo> updateTodo(Integer todoId, TodoRequest todoRequest) {
        log.info("Inicio del método updateTodo con id:{}", todoId);
        return todoRepository.findById(todoId)
                .flatMap(existingTodoEntity -> updateTodoEntity(existingTodoEntity, todoRequest));
    }

    private Mono<Todo> updateTodoEntity(TodoEntity existingTodoEntity, TodoRequest todoRequest) {
        Optional.ofNullable(todoRequest.getTask())
                .ifPresent(existingTodoEntity::setTask);
        Optional.ofNullable(todoRequest.getIsCompleted())
                .ifPresent(existingTodoEntity::setIsCompleted);

        return todoRepository.save(existingTodoEntity)
                .map(todoMapper::todoToTodoEntity)
                .as(transactionalOperator::transactional)
                .doOnError(throwable ->
                        log.error("Error en método updateTodoEntity {}", throwable.getMessage()))
                .doOnSuccess((user) ->
                        log.info("Fin del método updateTodoEntity"));
    }

    @Override
    public Mono<Void> deleteTodo(Integer todoId) {
        log.info("Inicio de método deleteTodo con id:{}", todoId);
        return todoRepository.deleteById(todoId)
                .doOnError(throwable ->
                        log.error("Error en método deleteTodo {}", throwable.getMessage()))
                .doOnSuccess((user) ->
                        log.info("Fin del método deleteTodo"));
    }
}
