package com.projects.meditrack.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@Getter
@AllArgsConstructor
@ToString
public class LoginResponse {
    private String message;
    private String status;
    private String token;
    private String name;
    private String usertype;
    private String phone_number;
}
