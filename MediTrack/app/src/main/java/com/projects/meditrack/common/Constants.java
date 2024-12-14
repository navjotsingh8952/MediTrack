package com.projects.meditrack.common;


import android.util.Patterns;

import com.projects.meditrack.models.Appointment;
import com.projects.meditrack.models.Medicine;

import java.util.List;

public class Constants {
    public static String name, email, phoneNumber;
    public static String projectName = "MediTrack";
    public static List<Medicine> medicineList;
    public static List<Appointment> appointmentList;

    // Method to get the enum value from a string
    public static UserType getUserTypeFromString(String userTypeString) {
        try {
            // Convert the string to the corresponding enum constant
            return UserType.valueOf(userTypeString.toUpperCase()); // Ensures case insensitivity
        } catch (IllegalArgumentException e) {
            // Handle the case where the string does not match any enum constants
            return null; // or throw an exception, depending on your use case
        }
    }

    public static boolean isValidEmail(String email) {
        return email != null && Patterns.EMAIL_ADDRESS.matcher(email).matches();
    }

    public enum UserType {
        DOCTOR, PATIENT
    }
}
