package com.projects.meditrack.login;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.projects.meditrack.R;
import com.projects.meditrack.common.Constants;
import com.projects.meditrack.common.IotApiService;
import com.projects.meditrack.common.RetrofitClient;
import com.projects.meditrack.models.SignupRequest;
import com.projects.meditrack.models.SignupResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RegisterActivity extends AppCompatActivity {
    private final Context context = RegisterActivity.this;
    ProgressDialog progressDialog;
    private EditText etEmail, etPassword, etName, etPhoneNumber;
    private RadioGroup rgUserType;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);


        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etPhoneNumber = findViewById(R.id.etPhoneNumber);
        rgUserType = findViewById(R.id.rgUserType);

        findViewById(R.id.registerButton).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = etName.getText().toString().trim();
                String email = etEmail.getText().toString().trim();
                String password = etPassword.getText().toString().trim();
                String phoneNumber = etPhoneNumber.getText().toString().trim();
                int selectedUserTypeId = rgUserType.getCheckedRadioButtonId();
                String userType = selectedUserTypeId == R.id.rbDoctor ? "Doctor" : "Patient";

                if (name.isEmpty() || email.isEmpty() || password.isEmpty() || phoneNumber.length() != 10) {
                    Toast.makeText(RegisterActivity.this, "Name/Email/Password/Phone Number invalid", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (userType.equals("Doctor")) {
                    if (!email.endsWith("meditrack.com")) {
                        Toast.makeText(RegisterActivity.this, "Email can't be registered as doctor user.", Toast.LENGTH_SHORT).show();
                        return;
                    }

                }
                progressDialog = new ProgressDialog(context);
                progressDialog.setMessage("Registering, please wait...");
                progressDialog.setCancelable(false); // Prevent dismissing by clicking outside
                progressDialog.show();
                signUp(name, email, password, userType, phoneNumber);
            }
        });
    }

    private void signUp(String name, String email, String password, String userType, String phoneNumber) {
        IotApiService iotApiService = RetrofitClient.getIotApiService();
        iotApiService.signup(new SignupRequest(name, email, password, userType, Constants.projectName, phoneNumber)).enqueue(new Callback<SignupResponse>() {
            @Override
            public void onResponse(Call<SignupResponse> call, Response<SignupResponse> response) {
                SignupResponse signupResponse = response.body();
                Log.d("TAG", "onResponse: " + signupResponse);
                if (signupResponse != null) {
                    if (signupResponse.getStatus().equals("success")) {
                        Toast.makeText(context, "Registration Successful", Toast.LENGTH_SHORT).show();
                        navigateToLoginActivity();
                    } else {
                        Toast.makeText(context, signupResponse.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(context, "Failed to save user data", Toast.LENGTH_SHORT).show();
                }
                progressDialog.cancel();
            }

            @Override
            public void onFailure(Call<SignupResponse> call, Throwable t) {

            }
        });
    }

    private void navigateToLoginActivity() {
        Intent intent;
        intent = new Intent(this, LoginActivity.class);
        startActivity(intent);
        finish();
    }
}
