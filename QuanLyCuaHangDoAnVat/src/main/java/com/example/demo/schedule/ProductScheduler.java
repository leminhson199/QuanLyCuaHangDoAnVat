package com.example.demo.schedule;

import com.example.demo.repository.ProductRepository;
import com.example.demo.util.SystemStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class ProductScheduler {

    @Autowired
    private ProductRepository productRepo;
    private final SystemStatus systemStatus;

    @Scheduled(fixedRate = 10000)
    public void logProductCount() {
        long count = productRepo.count();
        systemStatus.addLog("🕒 [" + java.time.LocalTime.now() + "] Hiện có " + count + " sản phẩm trong hệ thống.");
        systemStatus.setLastScheduleRun(LocalDateTime.now());
    }

}

