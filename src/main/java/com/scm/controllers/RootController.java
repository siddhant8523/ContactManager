package com.scm.controllers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ui.Model;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.ControllerAdvice;

import com.scm.entities.User;
import com.scm.halpers.Helper;
import com.scm.services.UserService;

@ControllerAdvice
@Slf4j
@RequiredArgsConstructor
public class RootController {

    private final UserService userService;

    @ModelAttribute
    public void addLoggedInUserInformation(Model model, Authentication authentication) {
        log.info("addLoggedInUserInformation method running from RootController");
        if (authentication == null) {
            return;
        }
        String username = Helper.getEmailOfLoggedInUser(authentication);
        log.info("User logged in: {}", username);
        User user = userService.getUserByEmail(username);
        log.info("RootController fetched user successfully");
        model.addAttribute("loggedInUser", user);
    }

}