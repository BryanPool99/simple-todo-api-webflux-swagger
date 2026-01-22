package com.bryandev.todo.service;

import com.bryandev.todo.model.Todo;
import com.bryandev.todo.model.TodoRequest;
import com.bryandev.todo.model.TodoResponse;
import reactor.core.publisher.Mono;

public interface TodoService {
    //LISTAR TAREAS USANDO RESPUESTA DE SCHEMA GENERADO
    Mono<TodoResponse> getTodos(String filter, String sort, Integer limit, Integer offset);

    //CREACION DE UNA TAREA
    Mono<Todo> createTodo(TodoRequest todoRequest);

    //ACTUALIZAR UNA TAREA EXISTENTE
    Mono<Todo> updateTodo(Integer todoId, TodoRequest todoRequest);

    //ELIMINAR UNA TAREA EN ESPECIFICO
    Mono<Void> deleteTodo(Integer todoId);
}
