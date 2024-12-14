package com.projects.meditrack.models;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Getter
public class User {
    public String name;
    public String email;
    public String userType;
    public String token;

}
