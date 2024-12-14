package com.projects.meditrack.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@Getter
@AllArgsConstructor
@ToString
public class LoginRequest {
    private String email;
    private String password;
    private String project_name;
}
