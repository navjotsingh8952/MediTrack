package com.projects.meditrack.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@Getter
@AllArgsConstructor
@ToString
public class SignupResponse {
    private String message;
    private String token;
    private String status;
}
