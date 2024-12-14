package com.projects.meditrack.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@AllArgsConstructor
@Getter
@ToString
public class HealthData {
    private int id;
    private String symptoms;
    private String diagnosis;
    private String prescription;
    private String medicine;
    private String email;
    private String createdAt;

}
