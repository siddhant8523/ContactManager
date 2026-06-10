package com.scm.halpers;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import jakarta.servlet.http.HttpSession;

@Component
@Slf4j
public class SessionHelper {


    public static void removeMessage() {
        try {
            log.info("Removing the registration message");
            HttpSession session = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes())
                    .getRequest().getSession();
            session.removeAttribute("message");
        } catch (Exception e) {
            log.error("Error removing message from session: {}", e.getMessage());
        }
    }

}