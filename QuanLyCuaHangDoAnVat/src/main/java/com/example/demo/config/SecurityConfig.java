package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // ✅ Tắt CSRF để form hoạt động dễ dàng
                .csrf(csrf -> csrf.disable())

                // ✅ Cho phép tất cả truy cập vào các đường dẫn login, logout, static
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/account/**", "/css/**", "/js/**", "/images/**").permitAll()
                        .anyRequest().permitAll() // Cho phép tạm thời (đã có Interceptor kiểm tra)
                )

                // ✅ Tắt hoàn toàn cơ chế form login mặc định của Spring Security
                .formLogin(form -> form.disable())

                // ✅ Tắt logout mặc định luôn (vì bạn có /account/logout riêng)
                .logout(logout -> logout.disable());

        return http.build();
    }
}
