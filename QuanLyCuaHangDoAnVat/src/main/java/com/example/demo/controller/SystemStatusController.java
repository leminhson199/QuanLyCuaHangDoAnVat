package com.example.demo.controller;

import com.example.demo.util.SystemStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

@RestController
public class SystemStatusController {

    @Autowired
    private SystemStatus systemStatus;

    private final CopyOnWriteArrayList<SseEmitter> emitters = new CopyOnWriteArrayList<>();

    @GetMapping(value = "/system-status", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter streamSystemStatus() {
        SseEmitter emitter = new SseEmitter(Long.MAX_VALUE);
        emitters.add(emitter);

        emitter.onCompletion(() -> emitters.remove(emitter));
        emitter.onTimeout(() -> emitters.remove(emitter));
        return emitter;
    }

    public void broadcastLog(String message) {
        for (SseEmitter emitter : emitters) {
            try {
                emitter.send(SseEmitter.event().data(message));
            } catch (IOException e) {
                emitters.remove(emitter);
            }
        }
    }

    // Test thử
    @GetMapping("/test-log")
    public String testLog() {
        String msg = "📢 Thông báo thử lúc " + java.time.LocalTime.now();
        systemStatus.addLog(msg);
        broadcastLog(msg);
        return "Đã gửi: " + msg;
    }

    @GetMapping("/api/system-status")
    public Map<String, Object> getSystemStatus() {
        return Map.of(
                "logs", systemStatus.getLogs(),
                "lastRun", systemStatus.getLastScheduleRun()
        );
    }
}
