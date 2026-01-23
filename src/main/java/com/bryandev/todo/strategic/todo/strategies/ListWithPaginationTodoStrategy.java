package com.bryandev.todo.strategic.todo.strategies;

import com.bryandev.todo.mapper.TodoMapper;
import com.bryandev.todo.model.TodoResponse;
import com.bryandev.todo.model.entities.TodoEntity;
import com.bryandev.todo.repository.TodoRepository;
import com.bryandev.todo.strategic.todo.TodoStrategy;
import com.bryandev.todo.util.enums.TodoFilterEnum;
import com.bryandev.todo.util.enums.TodoSortOrderEnum;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Map;
import java.util.function.Function;

@Service
@RequiredArgsConstructor
@Slf4j
public class ListWithPaginationTodoStrategy implements TodoStrategy {

    private final TodoRepository todoRepository;
    private final TodoMapper todoMapper;

    @Override
    public Mono<TodoResponse> retrieveTodo(Map<String, String> values, Integer limit, Integer offset, String sort) {
        log.info("INICIO DE ListWithPaginationTodoStrategy usando el map:{}", values);
        String searchTerm = values.get(TodoFilterEnum.TODO_FILTER.getCode());
        log.info("searchTerm :{}", searchTerm);
        return Mono.zip(
                        listTodoDB(searchTerm, limit, offset, sort).collectList(),
                        todoRepository.countListTodoBySearchTerm(searchTerm)
                )
                .map(tuple2 ->
                        todoMapper.toTodoResponse(tuple2.getT1().stream(), limit, offset, tuple2.getT2()));
    }

    private Flux<TodoEntity> listTodoDB(String searchTerm, Integer limit, Integer offset, String sort) {
        if (sort.isBlank() || sort.isEmpty()) {
            return todoRepository.getListWithPaginationByIdAsc(searchTerm, limit, offset);
        }
        Map<String, Function<String, Flux<TodoEntity>>> queries = Map.ofEntries(
                Map.entry(TodoSortOrderEnum.ID_ASC.getCode(), field ->
                        todoRepository.getListWithPaginationByIdAsc(searchTerm, limit, offset)),
                Map.entry(TodoSortOrderEnum.ID_DESC.getCode(), field ->
                        todoRepository.getListWithPaginationByIdDesc(searchTerm, limit, offset)),
                Map.entry(TodoSortOrderEnum.TASK_ASC.getCode(), field ->
                        todoRepository.getListWithPaginationByNameTaskAsc(searchTerm, limit, offset)),
                Map.entry(TodoSortOrderEnum.TASK_DESC.getCode(), field ->
                        todoRepository.getListWithPaginationByNameTaskDesc(searchTerm, limit, offset))
        );
        return queries.getOrDefault(sort, field -> Flux.defer(() ->
                Flux.error(new RuntimeException("Bad parameters")))).apply(sort);
    }
}