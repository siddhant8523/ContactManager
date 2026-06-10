package com.scm.services.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;
    @Value("${spring.mail.username}")
    private String fromEmail;

    public void sendLoginNotification(String toEmail, String username) {
        try {

            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            helper.setFrom(fromEmail);
            helper.setTo(toEmail);
            helper.setSubject("🔐 Security Alert - New Login");

            String html = """
                    <html>
                    <body style="font-family:Arial,sans-serif;background:#f4f4f4;padding:20px;">

                        <div style="max-width:600px;margin:auto;background:white;
                                    border-radius:12px;overflow:hidden;
                                    box-shadow:0 2px 10px rgba(0,0,0,0.1);">

                            <div style="background:#2563eb;color:white;
                                        padding:20px;text-align:center;">
                                <h1>🔐 Login Alert</h1>
                            </div>

                            <div style="padding:30px;">
                                <h2>Hello %s 👋</h2>

                                <div style="
                                    background:#fff3cd;
                                    border-left:5px solid #ffc107;
                                    padding:15px;
                                    margin:20px 0;
                                    border-radius:6px;">

                                    <strong>New Login Detected</strong><br>
                                    We detected a successful login to your account.
                                </div>

                                <p><strong>Time:</strong> %s</p>

                                <p>
                                    If this was you, no action is required.
                                </p>

                                <p style="color:#dc2626;font-weight:bold;">
                                    If this wasn't you, please secure your account immediately.
                                </p>
                            </div>

                            <div style="background:#f8fafc;
                                        text-align:center;
                                        padding:15px;
                                        color:#64748b;">
                                Smart Contact Manager
                            </div>

                        </div>

                    </body>
                    </html>
                    """
                    .formatted(username, java.time.LocalDateTime.now());

            helper.setText(html, true);

            mailSender.send(message);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}