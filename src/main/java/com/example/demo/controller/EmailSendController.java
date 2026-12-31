package com.example.demo.controller;

import com.example.demo.dto.request.EmailRequestDto;
import com.example.demo.dto.response.EmailResponseDto;
import com.example.demo.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmailSendController {

    @Autowired
    private EmailService emailService;

    @PostMapping("/sendEmail")
    public String sendEmail(@RequestBody EmailRequestDto requestDto) {
        System.out.println("Request on  Email controller");

        EmailResponseDto emailResponseDto = new EmailResponseDto();

        emailService.sendSimpleEmail(requestDto);
        return "Email Sent Please check inbox";
    }
}
