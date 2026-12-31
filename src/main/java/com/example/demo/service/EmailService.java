package com.example.demo.service;

import com.example.demo.dto.request.EmailRequestDto;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public EmailSendResult sendSimpleEmail(EmailRequestDto requestDto) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom("radheshyamb9@gmail.com");
            message.setTo(requestDto.getToEmail());
            message.setSubject(requestDto.getEmailSubject());
            message.setText(requestDto.getEmailBody());

            mailSender.send(message);
            return new EmailSendResult(true, "Email sent successfully.");
        } catch (MailException ex) {
//            log.error("Failed to send email to {}", requestDto.getToEmail(), ex);
            return new EmailSendResult(false, "Failed to send email: " + ex.getMessage());
        }
    }

    public record EmailSendResult(boolean sent, String message) {
    }
}
