package com.bryandev.todo.strategic.todo;

import com.bryandev.todo.strategic.todo.strategies.*;
import com.bryandev.todo.util.Util;
import com.bryandev.todo.util.enums.TodoStrategyTypeEnum;
import org.springframework.stereotype.Component;

import java.util.EnumMap;
import java.util.Map;

@Component
public class TodoStrategyFactory {
    private final Map<TodoStrategyTypeEnum, TodoStrategy> strategies = new EnumMap<>(TodoStrategyTypeEnum.class);

    public TodoStrategyFactory(
            ListWithPaginationTodoStrategy listWithPaginationTodoStrategy,
            GetByIdTodoStrategy getByIdTodoStrategy,
            SearchTodoStrategy searchTodoStrategy,
            ListCompleteTodoStrategy listCompleteTodoStrategy,
            ListNoCompleteTodoStrategy listNoCompleteTodoStrategy
    ) {
        strategies.put(TodoStrategyTypeEnum.LIST_WITH_PAGINATION_TODO, listWithPaginationTodoStrategy);
        strategies.put(TodoStrategyTypeEnum.GET_BY_ID_TODO, getByIdTodoStrategy);
        strategies.put(TodoStrategyTypeEnum.SEARCH_TERM_TODO, searchTodoStrategy);
        strategies.put(TodoStrategyTypeEnum.LIST_COMPLETED_TODO, listCompleteTodoStrategy);
        strategies.put(TodoStrategyTypeEnum.LIST_NO_COMPLETED_TODO, listNoCompleteTodoStrategy);
    }

    public TodoStrategy getStrategy(String retrieveType) {
        return strategies.get(Util.getTodoStrategic().get(retrieveType));
    }
}
