package com.bryandev.todo.controller;


import com.bryandev.todo.model.Todo;
import com.bryandev.todo.model.TodoRequest;
import com.bryandev.todo.model.TodoResponse;
import com.bryandev.todo.service.TodoService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Mono;

import java.util.Map;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@WebFluxTest(TodoController.class)
class TodoControllerTest {
    @Autowired
    private WebTestClient webTestClient;

    @MockitoBean
    private TodoService todoService;

    @Test
    @DisplayName("when controller response 200 correctly")
    void whenControllerResponse200Correctly() {
        //ARRANGE -> CONFIGURACIONES INCIALES PARA NUESTRO TEST
        var mockResponse = mock(TodoResponse.class);

        when(todoService.getTodos(anyString(), any(), any(), any()))
                .thenReturn(Mono.just(mockResponse));
        //ACT & ASSERT -> EJECUCION Y VALIDACION DE FLUJO
        webTestClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/v1/todo")
                        .queryParam("filter", "retrieveType:GBI")
                        .build()
                )
                .exchange()
                .expectStatus().isOk()
                .expectBody(TodoResponse.class);

    }

    @Test
    @DisplayName("when created new todo my controller response 201")
    void whenCreatedNewTodoMyControllerResponse201() {
        //ARRAGE
        var mockResponseCreated = mock(Todo.class);
        var todoRequest = mock(TodoRequest.class);
        when(todoService.createTodo(any(TodoRequest.class)))
                .thenReturn(Mono.just(mockResponseCreated));

        //ACT & ASSERT
        webTestClient.post()
                .uri("/api/v1/todo")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(todoRequest)
                .exchange()
                .expectStatus().isCreated()
                .expectHeader().contentType(MediaType.APPLICATION_JSON)
                .expectBody(Todo.class);
    }

    @Test
    @DisplayName("when updated todo with id my controller response 200")
    void whenUpdatedTodoWithIdMyControllerResponse200() {
        //ARRAGE
        var mockResponseUpdated = mock(Todo.class);
        Integer todoId = 1;
        Map<String, Object> partial = Map.of(
                "task", "todo createed",
                "is_completed", true
        );
        when(todoService.updateTodo(anyInt(), any(TodoRequest.class)))
                .thenReturn(Mono.just(mockResponseUpdated));

        //ACT & ASSERT
        webTestClient.patch()
                .uri("/api/v1/todo/{todoId}", todoId)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(partial)
                .exchange()
                .expectStatus().isOk()
                .expectBody(Todo.class);
    }

    @Test
    @DisplayName("when delete todo by id my controller response 204")
    void whenDeleteTodoByIdMyControllerResponse204() {
        //ARRANGE
        Integer todoId = 1;

        when(todoService.deleteTodo(anyInt()))
                .thenReturn(Mono.empty());

        //ACT & ASSERT
        webTestClient.delete()
                .uri("/api/v1/todo/{todoId}", todoId)
                .exchange()
                .expectStatus().isNoContent()
                .expectBody().isEmpty();
    }
}