package com.projects.meditrack.common;


import com.projects.meditrack.models.ApiResponse;
import com.projects.meditrack.models.HealthData;
import com.projects.meditrack.models.LoginRequest;
import com.projects.meditrack.models.LoginResponse;
import com.projects.meditrack.models.Medicine;
import com.projects.meditrack.models.PrescriptionRequest;
import com.projects.meditrack.models.SignupRequest;
import com.projects.meditrack.models.SignupResponse;
import com.projects.meditrack.models.UserResponse;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface IotApiService {


    @POST("/api/login.php")
    Call<LoginResponse> login(@Body LoginRequest request);

    @POST("/api/signup.php")
    Call<SignupResponse> signup(@Body SignupRequest request);


    @GET("/api/getUserDetails.php")
    Call<UserResponse> getUserDetails(
            @Query("email") String email,
            @Query("project_name") String projectName);

    @GET("/medi-track/medicine.php")
    Call<List<Medicine>> getAllMedicines();

    @POST("/medi-track/healthData.php")
    Call<ApiResponse> createPrescription(@Body PrescriptionRequest request);

    @GET("/medi-track/healthData.php")
    Call<List<HealthData>> gatHealthData(@Query("email") String email);


}