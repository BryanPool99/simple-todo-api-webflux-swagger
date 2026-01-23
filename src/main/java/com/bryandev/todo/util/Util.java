package com.bryandev.todo.util;

import com.bryandev.todo.util.constants.Constants;
import com.bryandev.todo.util.enums.TodoStrategyTypeEnum;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class Util {
    public static Map<String,String> parseStringToMap(String input){
        return Optional.ofNullable(input)
                .filter(value -> !value.isEmpty())
                .map(value -> Stream.of(value.split(Constants.COMMMA))
                        .map(entry -> entry.split(Constants.COLON))
                        .collect(Collectors.toMap(
                                parts -> parts[0].trim(), parts -> parts.length > 1 ? parts[1].trim() :
                                        Constants.EMPTY,
                                (existing, replacement) -> replacement, HashMap::new
                        ))
                )
                .orElseGet(HashMap::new);
    }

    public static Map<String, TodoStrategyTypeEnum> getTodoStrategic() {
        return Arrays.stream(TodoStrategyTypeEnum.values())
                .collect(Collectors.toMap(TodoStrategyTypeEnum::getCode,
                        categoryStrategyTypeEnum -> categoryStrategyTypeEnum));
    }
}
