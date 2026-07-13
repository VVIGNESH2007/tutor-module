package com.example.Tutor_login.dto;

import lombok.Data;

@Data
public class TutorSignupRequest {

    private String fullName;
    private String email;
    private String password;
    private String expertise;
    private Integer experience;
    private String bio;
    private String availability;
}