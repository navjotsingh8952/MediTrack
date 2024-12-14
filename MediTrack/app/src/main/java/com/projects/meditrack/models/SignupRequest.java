package com.projects.meditrack.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@Getter
@AllArgsConstructor
@ToString
public class SignupRequest {
    private String name;
    private String email;
    private String password;
    private String usertype;
    private String project_name;
    private String phone_number;
}
