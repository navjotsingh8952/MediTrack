package com.projects.meditrack.login;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.projects.meditrack.R;
import com.projects.meditrack.common.Constants;
import com.projects.meditrack.common.IotApiService;
import com.projects.meditrack.common.RetrofitClient;
import com.projects.meditrack.doctor.DoctorActivity;
import com.projects.meditrack.models.LoginRequest;
import com.projects.meditrack.models.LoginResponse;
import com.projects.meditrack.patient.PatientActivity;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivity extends AppCompatActivity {
    private final Context context = LoginActivity.this;
    ProgressDialog progressDialog;
    private EditText loginEmailEditText, loginPasswordEditText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        loginEmailEditText = findViewById(R.id.loginEmailEditText);
        loginPasswordEditText = findViewById(R.id.loginPasswordEditText);
        listeners();

    }

    private void listeners() {
        findViewById(R.id.registerTextView).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
                startActivity(intent);
                finish();
            }
        });
        findViewById(R.id.loginButton).setOnClickListener(v -> {
            progressDialog = new ProgressDialog(this);
            progressDialog.setMessage("Logging in, please wait...");
            progressDialog.setCancelable(false); // Prevent dismissing by clicking outside
            progressDialog.show();
            String email = loginEmailEditText.getText().toString().trim();
            String password = loginPasswordEditText.getText().toString().trim();

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(LoginActivity.this, "Email and Password cannot be empty", Toast.LENGTH_SHORT).show();
                return;
            }
            doLogin(email, password);
        });
    }

    private void doLogin(String email, String password) {
        IotApiService apiService = RetrofitClient.getIotApiService();
        apiService.login(new LoginRequest(email, password, Constants.projectName)).enqueue(new Callback<LoginResponse>() {
            @Override
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
                LoginResponse loginResponse = response.body();
                Log.d("TAG", "onResponse: " + loginResponse);
                if (loginResponse != null) {
                    if (loginResponse.getStatus().equals("success")) {
                        String userType = loginResponse.getUsertype();
                        String name = loginResponse.getName();
                        String phoneNumber = loginResponse.getPhone_number();
                        Constants.email = email;
                        Constants.name = name;
                        SharedPreferences sharedPreferences = getSharedPreferences("MyPrefs", MODE_PRIVATE);
                        SharedPreferences.Editor editor = sharedPreferences.edit();
                        editor.putString("email", email);
                        editor.putString("userType", userType);
                        editor.putString("name", name);
                        editor.putString("phoneNumber", phoneNumber);
                        editor.putBoolean("isLoggedIn", true);
                        editor.apply();
                        // Access the user data
                        // Perform other operations with the retrieved user data
                        Toast.makeText(context, "Login Successful", Toast.LENGTH_SHORT).show();
                        if (Constants.getUserTypeFromString(userType) == Constants.UserType.DOCTOR) {
                            Intent intent = new Intent(context, DoctorActivity.class);
                            startActivity(intent);
                            finish();
                        } else {
                            Intent intent = new Intent(context, PatientActivity.class);
                            startActivity(intent);
                            finish();
                        }
                    } else {

                        Toast.makeText(LoginActivity.this, loginResponse.getMessage(), Toast.LENGTH_SHORT).show();
                    }

                } else {
                    loginPasswordEditText.setText("");
                    Toast.makeText(LoginActivity.this, "Login Failed", Toast.LENGTH_SHORT).show();
                }
                progressDialog.dismiss();
            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {

            }
        });
    }

}
