package com.bryandev.todo.mapper;

import com.bryandev.todo.model.Todo;
import com.bryandev.todo.model.entities.TodoEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TodoMapper {
    @Mapping(target = "id", source = "todoId")
    @Mapping(target = "createdAt", ignore = true )
    Todo todoToTodoEntity(TodoEntity todoEntity);
}
