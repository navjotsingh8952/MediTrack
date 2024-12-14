package com.projects.meditrack.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
@AllArgsConstructor
public class PrescriptionRequest {
    private String symptoms;
    private String diagnosis;
    private String prescription;
    private String medicine;
    private String medicineCount;
    private String email;

}
