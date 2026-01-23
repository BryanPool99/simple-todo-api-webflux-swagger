package com.bryandev.todo.util.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum TodoSortOrderEnum {
    ID_ASC("id,asc"),
    ID_DESC("id,desc"),
    TASK_ASC("task,asc"),
    TASK_DESC("task,desc");
    private String code;
}
