package com.example.demo.util;

import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

@Component
public class SystemStatus {
    private final List<String> logs = new LinkedList<>();
    private LocalDateTime lastScheduleRun;

    public synchronized void addLog(String log) {
        if (logs.size() > 10) logs.remove(0); // chỉ giữ 10 log gần nhất
        logs.add(log);
    }

    public List<String> getLogs() {
        return Collections.unmodifiableList(logs);
    }

    public void setLastScheduleRun(LocalDateTime time) {
        this.lastScheduleRun = time;
    }

    public LocalDateTime getLastScheduleRun() {
        return lastScheduleRun;
    }
}
