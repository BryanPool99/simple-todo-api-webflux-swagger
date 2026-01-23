package com.bryandev.todo.mapper;

import com.bryandev.todo.model.MetadataResponse;
import com.bryandev.todo.model.Todo;
import com.bryandev.todo.model.TodoResponse;
import com.bryandev.todo.model.entities.TodoEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.stream.Stream;

@Mapper(componentModel = "spring", imports = {java.time.OffsetDateTime.class})
public interface TodoMapper {

    @Mapping(target = "id", source = "todoId")
    Todo todoToTodoEntity(TodoEntity todoEntity);

    @Mapping(target = "data", source = "todos")
    @Mapping(target = "metadata", expression = "java(toMetadataResponse(limit,offset,totalElements))")
    @Mapping(target = "result", constant = "true")
    @Mapping(target = "timestamp", expression = "java(OffsetDateTime.now())")
    TodoResponse toTodoResponse(Stream<TodoEntity> todos, Integer limit, Integer offset, long totalElements);

    MetadataResponse toMetadataResponse(Integer limit, Integer offset, long totalElements);

    List<Todo> toListTodo(List<TodoEntity> todoEntityList);

    //Conversión LocalDateTime → OffsetDateTime
    default OffsetDateTime map(LocalDateTime localDateTime) {
        if (localDateTime==null) return null;
        return localDateTime.atOffset(ZoneOffset.UTC);
    }

    //Conversión OffsetDateTime → LocalDateTime
    default LocalDateTime map(OffsetDateTime offsetDateTime) {
        if (offsetDateTime==null) return null;
        return offsetDateTime.toLocalDateTime();
    }

}
