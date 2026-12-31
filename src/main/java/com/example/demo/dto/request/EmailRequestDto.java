package com.example.demo.dto.request;

import lombok.Data;

@Data
public class EmailRequestDto {

    private String toEmail;
    private String emailSubject;
    private String emailBody;
}
