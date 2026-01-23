package com.bryandev.todo.util.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum TodoFilterEnum {
    TODO_FILTER("searchTerm"),
    TODO_ID("todoId"),
    TODO_RETRIVE_TYPE("retrieveType");
    private String code;
}
