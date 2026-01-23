package com.bryandev.todo.util.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum TodoStrategyTypeEnum {

    LIST_WITH_PAGINATION_TODO("LWPT"),
    GET_BY_ID_TODO("GBIT"),
    SEARCH_TERM_TODO("STT"),
    LIST_COMPLETED_TODO("LCT"),
    LIST_NO_COMPLETED_TODO("LNCT");

    private String code;
}
