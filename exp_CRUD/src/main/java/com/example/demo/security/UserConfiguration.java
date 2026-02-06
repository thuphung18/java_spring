package com.example.demo.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;

@Configuration
public class UserConfiguration {

    // Dùng JDBC để quản lý user trong database (users, authorities)
    @Bean
    public JdbcUserDetailsManager jdbcUserDetailsManager(DataSource dataSource) {
        return new JdbcUserDetailsManager(dataSource);
    }

    // Cấu hình bảo mật
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        // Cho phép mọi người truy cập CRUD sinh viên
                        .requestMatchers("/students/**").permitAll()
                        // Các request khác yêu cầu đăng nhập
                        .anyRequest().authenticated()
                )
                // Dùng trang login mặc định của Spring Security
                .formLogin(Customizer.withDefaults())
                // Cho phép logout
                .logout(logout -> logout.permitAll())
                // Tắt CSRF để tránh lỗi khi test form POST
                .csrf(csrf -> csrf.disable());

        return http.build();
    }
}
