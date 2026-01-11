package com.example.task.event;

public class StatusUpdatedEvent {
	private final int statusId;

    public StatusUpdatedEvent(int statusId) {
        this.statusId = statusId;
    }

    public int getTaskId() {
        return statusId;
    }
}
