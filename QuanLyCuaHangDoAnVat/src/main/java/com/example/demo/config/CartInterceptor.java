package com.example.demo.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.servlet.HandlerInterceptor;

public class CartInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        HttpSession session = request.getSession(false);

        if (session != null && request.getRequestURI().contains("/cart")) {
            Object cartMsg = session.getAttribute("cartMessage");
            if (cartMsg != null) {
                System.out.println("🧩 Interceptor chạy. cartMessage = " + cartMsg);
            }
        }
        return true;
    }
}
