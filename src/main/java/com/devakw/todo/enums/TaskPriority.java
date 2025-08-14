package com.devakw.todo.enums;

import lombok.Getter;

@Getter
public enum TaskPriority {
    LOW("Low"),
    MEDIUM("Medium"),
    HIGH("High");

    private final String value;

    TaskPriority(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return value;
    }
}
