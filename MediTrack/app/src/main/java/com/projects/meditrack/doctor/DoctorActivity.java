package com.projects.meditrack.doctor;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.projects.meditrack.R;
import com.projects.meditrack.common.Constants;
import com.projects.meditrack.common.IotApiService;
import com.projects.meditrack.common.RetrofitClient;
import com.projects.meditrack.models.UserResponse;
import com.projects.meditrack.login.LoginActivity;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class DoctorActivity extends AppCompatActivity {
    private final Context context = DoctorActivity.this;

    private ProgressDialog progressDialog;
    private EditText etEmail, etName, etPhoneNumber;
    private View viewName, viewPhoneNumber;
    private Button btnCreatePrescription;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctor);
        initializations();
        listeners();

    }

    private void listeners() {
        findViewById(R.id.btnCreatePrescription).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String email = etEmail.getText().toString().trim();

                if (Constants.isValidEmail(email)) {
                    if (btnCreatePrescription.getText().toString().equals("Create")) {
                        checkUser(email);
                    } else {
                        registerUser(email);
                    }
                } else {
                    Toast.makeText(context, "Invalid email", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void registerUser(String email) {

    }

    private void checkUser(String email) {
        IotApiService iotApiService = RetrofitClient.getIotApiService();
        iotApiService.getUserDetails(email, Constants.projectName).enqueue(new Callback<UserResponse>() {
            @Override
            public void onResponse(Call<UserResponse> call, Response<UserResponse> response) {
                UserResponse userResponse = response.body();
                assert userResponse != null;
                if (userResponse.getStatus().equals("success")) {
                    if (userResponse.getUser().getUsertype().equals("Patient")) {
                        Intent intent = new Intent(context, PatientDetailsActivity.class);
                        intent.putExtra("name", userResponse.getUser().getName());
                        intent.putExtra("phoneNumber", userResponse.getUser().getPhone_number());
                        intent.putExtra("email", userResponse.getUser().getEmail());
                        startActivity(intent);
                    } else {

                        Toast.makeText(context, "User registered as doctor.", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(context, userResponse.getMessage(), Toast.LENGTH_SHORT).show();

                    if (userResponse.getMessage().equals("User not found.")) {
//                        viewName.setVisibility(View.VISIBLE);
//                        viewPhoneNumber.setVisibility(View.VISIBLE);
//                        btnCreatePrescription.setText(getString(R.string.register));
                    }

                }

            }

            @Override
            public void onFailure(Call<UserResponse> call, Throwable t) {

            }
        });
    }

    private void initializations() {
        btnCreatePrescription = findViewById(R.id.btnCreatePrescription);
        etEmail = findViewById(R.id.etEmail);
        etName = findViewById(R.id.etName);
        etPhoneNumber = findViewById(R.id.etPhoneNumber);

        viewName = findViewById(R.id.viewName);
        viewPhoneNumber = findViewById(R.id.viewPhoneNumber);


        viewName.setVisibility(View.GONE);
        viewPhoneNumber.setVisibility(View.GONE);
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.actionLogout) {
            SharedPreferences sharedPreferences = getSharedPreferences("MyPrefs", MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("email", null);
            editor.putString("userType", null);
            editor.putString("name", null);
            editor.putString("phoneNumber", null);
            editor.putBoolean("isLoggedIn", false);

            editor.apply();

            Intent intent = new Intent(context, LoginActivity.class);
            startActivity(intent);
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    protected void onStart() {
        super.onStart();
        initializations();
    }
}