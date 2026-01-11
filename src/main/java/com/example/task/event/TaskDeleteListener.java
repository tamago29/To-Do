package com.example.task.event;

import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import com.example.task.sse.SseService;

@Component
public class TaskDeleteListener {
	private final SseService sseService;

    public TaskDeleteListener(SseService sseService) {
        this.sseService = sseService;
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void onDeleted(TaskDeletedEvent event) {
        sseService.sendDelete();
    }

}
