package com.example.demo.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class NotificationController {
    @GetMapping("/clear-cart-message")
    @ResponseBody
    public void clearCartMessage(HttpSession session) {
        session.removeAttribute("cartMessage");
    }
}

