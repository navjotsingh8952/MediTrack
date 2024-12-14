package com.projects.meditrack.doctor;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.projects.meditrack.R;
import com.projects.meditrack.common.Constants;
import com.projects.meditrack.patient.HealthDataActivity;
import com.projects.meditrack.common.IotApiService;
import com.projects.meditrack.common.RetrofitClient;
import com.projects.meditrack.models.Medicine;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PatientDetailsActivity extends AppCompatActivity {
    private final Context context = PatientDetailsActivity.this;
    private TextView tvEmail, tvPhoneNumber, tvName;
    private String name, email, phoneNumber;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patient_details);
        initializations();
        listeners();
    }

    private void listeners() {
        findViewById(R.id.btnDiagnose).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(context, DiagnoseActivity.class);
                intent.putExtra("name", name);
                intent.putExtra("phoneNumber", phoneNumber);
                intent.putExtra("email", email);
                startActivity(intent);
            }
        });
        findViewById(R.id.btnHistoricalData).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent = new Intent(context, HealthDataActivity.class);
                intent.putExtra("name", name);
                intent.putExtra("phoneNumber", phoneNumber);
                intent.putExtra("email", email);
                startActivity(intent);
            }
        });
    }

    private void initializations() {
        getSupportActionBar().setDisplayHomeAsUpEnabled(true); // Show the back button
        getSupportActionBar().setHomeButtonEnabled(true); // This ensures the button is clickable

        tvName = findViewById(R.id.tvName);
        tvEmail = findViewById(R.id.tvEmail);
        tvPhoneNumber = findViewById(R.id.tvPhoneNumber);
        Intent intent = getIntent();

        name = intent.getStringExtra("name");
        email = intent.getStringExtra("email");
        phoneNumber = intent.getStringExtra("phoneNumber");

        tvName.setText(name);
        tvEmail.setText(email);
        tvPhoneNumber.setText(phoneNumber);
        getMedicines();
    }

    private void getMedicines() {
        IotApiService apiService = RetrofitClient.getIotApiService();
        apiService.getAllMedicines().enqueue(new Callback<List<Medicine>>() {
            @Override
            public void onResponse(Call<List<Medicine>> call, Response<List<Medicine>> response) {
                List<Medicine> medicineList = response.body();
                if (medicineList != null) {
                    Constants.medicineList = medicineList;
                }
            }

            @Override
            public void onFailure(Call<List<Medicine>> call, Throwable t) {

            }
        });
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle back button press
        if (item.getItemId() == android.R.id.home) {
            onBackPressed();  // Navigate back to the previous activity
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}