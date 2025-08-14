package com.devakw.todo.event;

import com.devakw.todo.entity.Task;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class TaskEventListener {
    @EventListener
    public void onTaskCreated(TaskCreatedEvent event) {
        Task task = event.getSource();
        System.out.println("New Task created : " + task.getTitle() + " (Priority : " + task.getPriority() + ")");
    }
}
