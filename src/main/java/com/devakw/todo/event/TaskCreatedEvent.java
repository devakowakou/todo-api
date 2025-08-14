package com.devakw.todo.event;

import com.devakw.todo.entity.Task;
import org.springframework.context.ApplicationEvent;

public class TaskCreatedEvent extends ApplicationEvent {
    public TaskCreatedEvent(Task task) {
        super(task);
    }

    @Override
    public Task getSource() {
        return (Task) super.getSource();
    }
}
