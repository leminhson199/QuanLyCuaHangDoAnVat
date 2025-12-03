package com.example.demo.config;

import com.example.demo.model.Users;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {

        HttpSession session = request.getSession(false);
        String uri = request.getRequestURI();


        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("/account/login");
            return false;
        }


        Users user = (Users) session.getAttribute("user");


        if ("USER".equalsIgnoreCase(user.getRole())) {
            boolean allowed =
                    uri.startsWith("/order") ||
                            uri.startsWith("/cart") ||
                            uri.startsWith("/invoice/form") ||
                            uri.startsWith("/account/logout");

            if (!allowed) {
                response.sendRedirect("/order?accessDenied");
                return false;
            }
        }


        return true;
    }
}
