package com.example.demo.controller;

import com.example.demo.model.Users;
import com.example.demo.repository.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final UsersRepository userRepo;

    // 📋 Trang chính admin + tìm kiếm
    @GetMapping
    public String adminPage(@RequestParam(required = false) String keyword, Model model) {
        List<Users> users;
        if (keyword != null && !keyword.isEmpty()) {
            users = userRepo.findByUsernameContainingIgnoreCase(keyword);
        } else {
            users = userRepo.findAll();
        }

        model.addAttribute("users", users);
        model.addAttribute("keyword", keyword);
        model.addAttribute("userForm", new Users()); // form thêm/sửa

        return "admin"; // tên file admin.html
    }

    // 📝 Lưu user (thêm/sửa)
    @PostMapping("/save")
    public String saveUser(@ModelAttribute("userForm") Users user) {
        userRepo.save(user);
        return "redirect:/admin";
    }

    // ✏️ Sửa user
    @GetMapping("/edit/{id}")
    public String editUser(@PathVariable Long id, Model model) {
        Users editUser = userRepo.findById(id).orElse(new Users());
        model.addAttribute("userForm", editUser);
        model.addAttribute("users", userRepo.findAll());
        return "redirect:/admin";
    }

    // ❌ Xóa user
    @GetMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        userRepo.deleteById(id);
        return "redirect:/admin";
    }
}
