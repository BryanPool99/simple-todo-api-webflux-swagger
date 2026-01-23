package com.bryandev.todo.repository;

import com.bryandev.todo.model.entities.TodoEntity;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface TodoRepository extends R2dbcRepository<TodoEntity, Integer> {
    @Query(value = """
            select COUNT(t.id) from todos t
            where (:searchTerm is null) or (TRIM(UPPER(t.task)) LIKE '%' || TRIM(UPPER(:searchTerm)) || '%')
            """)
    Mono<Long> countListTodoBySearchTerm(String searchTerm);

    @Query(value = """
            select t.* from todos t
            where (:searchTerm is null) or (TRIM(UPPER(t.task)) LIKE '%' || TRIM(UPPER(:searchTerm)) || '%')
            order by t.id asc
            limit :limit offset :offset
            """)
    Flux<TodoEntity> getListWithPaginationByIdAsc(String searchTerm, Integer limit, Integer offset);

    @Query(value = """
            select t.* from todos t
            where (:searchTerm is null) or (TRIM(UPPER(t.task)) LIKE '%' || TRIM(UPPER(:searchTerm)) || '%')
            order by t.id desc
            limit :limit offset :offset
            """)
    Flux<TodoEntity> getListWithPaginationByIdDesc(String searchTerm, Integer limit, Integer offset);

    @Query(value = """
            select t.* from todos t
            where (:searchTerm is null) or (TRIM(UPPER(t.task)) LIKE '%' || TRIM(UPPER(:searchTerm)) || '%')
            order by t.task asc
            limit :limit offset :offset
            """)
    Flux<TodoEntity> getListWithPaginationByNameTaskAsc(String searchTerm, Integer limit, Integer offset);

    @Query(value = """
            select t.* from todos t
            where (:searchTerm is null) or (TRIM(UPPER(t.task)) LIKE '%' || TRIM(UPPER(:searchTerm)) || '%')
            order by t.task desc
            limit :limit offset :offset
            """)
    Flux<TodoEntity> getListWithPaginationByNameTaskDesc(String searchTerm, Integer limit, Integer offset);

    @Query(value = """
            select * from todos t
            where t.id = :todoId
            """)
    Mono<TodoEntity> getTodoEntityByTodoId(Integer todoId);

    @Query(value = """
            select * from todos t
            where t.is_completed is true
            and ((:searchTerm is null) or (TRIM(UPPER(t.task)) LIKE '%' || TRIM(UPPER(:searchTerm)) || '%'));
            """)
    Flux<TodoEntity> getTodosCompleted(String searchTerm);

    @Query(value = """
            select * from todos t
            where t.is_completed is false
            and ((:searchTerm is null) or (TRIM(UPPER(t.task)) LIKE '%' || TRIM(UPPER(:searchTerm)) || '%'));
            """)
    Flux<TodoEntity> getTodosNotCompleted(String searchTerm);
}
