package com.example.task.sse;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import org.springframework.stereotype.Service;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@Service
public class SseService {
	
	private final List<SseEmitter> emitters = new CopyOnWriteArrayList<>();

    public SseEmitter connect() {
        SseEmitter emitter = new SseEmitter(0L);
        emitters.add(emitter);

        emitter.onCompletion(() -> emitters.remove(emitter));
        emitter.onTimeout(() -> emitters.remove(emitter));

        return emitter;
    }

    public void send() {
        for (SseEmitter emitter : emitters) {
            try {
                emitter.send("updated");
            } catch (Exception e) {
                emitters.remove(emitter);
            }
        }
    }
    
    public void sendAdd() {
        for (SseEmitter emitter : emitters) {
            try {
                emitter.send("add");
            } catch (Exception e) {
                emitters.remove(emitter);
            }
        }
    }
    
    public void sendDelete() {
        for (SseEmitter emitter : emitters) {
            try {
                emitter.send("delete");
            } catch (Exception e) {
                emitters.remove(emitter);
            }
        }
    }

}
