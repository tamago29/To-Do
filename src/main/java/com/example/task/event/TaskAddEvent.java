package com.example.task.event;

public class TaskAddEvent {
	private final int taskId;

    public TaskAddEvent(int taskId) {
        this.taskId = taskId;
    }

    public int getTaskId() {
        return taskId;
    }

}
