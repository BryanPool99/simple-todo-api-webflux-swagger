package com.bryandev.todo.model.entities;

import com.bryandev.todo.util.constants.Constants;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Table(name = Constants.TABLE_TODO, schema = Constants.SCHEMA_TODO)
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TodoEntity {
    @Id
    @Column("id")
    private Integer todoId;

    //@Column("task")
    private String task;

    @Column("is_completed")
    private Boolean isCompleted;

    @Column("created_at")
    private LocalDateTime createdAt;
}
