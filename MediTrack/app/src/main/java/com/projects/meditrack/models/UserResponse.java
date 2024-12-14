package com.projects.meditrack.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@ToString
@AllArgsConstructor
@Getter
public class UserResponse {

    private String status;
    private String message;
    private User user;

    @ToString
    @AllArgsConstructor
    @Getter
    public static class User {
        private String name;
        private String email;
        private String usertype;
        private String phone_number;
    }
}
