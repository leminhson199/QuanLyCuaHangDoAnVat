package com.example.demo.config;

import com.example.demo.util.SystemStatus;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class LoggingInterceptor implements HandlerInterceptor {

    private final SystemStatus systemStatus;

//    @Override
//    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
//        systemStatus.addLog("! [" + LocalDateTime.now() + "] Truy cập URL: " + request.getRequestURI());
//        return true;
//    }
}
