package com.scm.config;

import java.io.IOException;
import java.util.concurrent.CompletableFuture;

import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import com.scm.entities.User;
import com.scm.services.impl.EmailService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class LoginSuccessHandler implements AuthenticationSuccessHandler {

    private final EmailService emailService;

    @Override
    public void onAuthenticationSuccess(
            HttpServletRequest request,
            HttpServletResponse response,
            Authentication authentication) throws IOException {
        log.info("=== LoginSuccessHandler Triggered ===");
        User user = (User) authentication.getPrincipal();

        CompletableFuture.runAsync(() -> emailService.sendLoginNotification(
                user.getEmail(),
                user.getUsername()));

        response.sendRedirect("/user/profile");
    }
}