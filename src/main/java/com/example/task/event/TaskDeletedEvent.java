package com.example.task.event;

public class TaskDeletedEvent {
	private final int taskId;

    public TaskDeletedEvent(int taskId) {
        this.taskId = taskId;
    }

    public int getTaskId() {
        return taskId;
    }
}
