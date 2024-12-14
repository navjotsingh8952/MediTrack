package com.projects.meditrack.doctor;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.projects.meditrack.R;
import com.projects.meditrack.adapters.MedicinePickerAdapter;
import com.projects.meditrack.common.Constants;
import com.projects.meditrack.common.IotApiService;
import com.projects.meditrack.common.RetrofitClient;
import com.projects.meditrack.models.ApiResponse;
import com.projects.meditrack.models.CheckboxItem;
import com.projects.meditrack.models.Medicine;
import com.projects.meditrack.models.PrescriptionRequest;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DiagnoseActivity extends AppCompatActivity {
    private final Context context = DiagnoseActivity.this;
    private String email;
    private List<CheckboxItem> checkboxList;
    private EditText etSymptoms, etDiagnosis, etPrescription;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_diagnose);
        initializations();
        listeners();
    }

    private void listeners() {
        findViewById(R.id.btnSave).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                createPrescription();
            }
        });

        findViewById(R.id.cvMedicinePicker).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showMedicinePickerDialog();
            }
        });
    }

    private void createPrescription() {
        List<Integer> medIds = new ArrayList<>();
        List<Integer> medCount = new ArrayList<>();
        for (CheckboxItem checkboxItem : checkboxList) {
            if (checkboxItem.isChecked()) {
                medIds.add(checkboxItem.getId());
                medCount.add(checkboxItem.getCount());
            }
        }

        String commaSeparatedMedicine = medIds.stream()
                .map(String::valueOf) // Convert each integer to a String
                .collect(Collectors.joining(","));
        String commaSeparatedCount = medCount.stream()
                .map(String::valueOf) // Convert each integer to a String
                .collect(Collectors.joining(","));
        String prescription = etPrescription.getText().toString();
        String symptoms = etSymptoms.getText().toString();
        String diagnosis = etDiagnosis.getText().toString();


        IotApiService apiService = RetrofitClient.getIotApiService();
        apiService.createPrescription(new PrescriptionRequest(symptoms, diagnosis, prescription, commaSeparatedMedicine, commaSeparatedCount, email)).enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                ApiResponse apiResponse = response.body();
                assert apiResponse != null;
                if (apiResponse.getStatus().equals("success")) {
                    Toast.makeText(context, apiResponse.getMessage(), Toast.LENGTH_SHORT).show();

                    DiagnoseActivity.super.onBackPressed();
                }
            }

            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {

            }
        });
    }

    private void showMedicinePickerDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Select Medicines");

        // Create a custom view with a list of medicines and counters
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_medicine_picker, null);
        RecyclerView recyclerView = dialogView.findViewById(R.id.rvMedicinePicker);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Create a list of CheckboxItem objects with counters

        // Set the adapter for RecyclerView
        MedicinePickerAdapter adapter = new MedicinePickerAdapter(checkboxList);
        recyclerView.setAdapter(adapter);

        builder.setView(dialogView);

        // Add positive button
        builder.setPositiveButton("Done", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                StringBuilder selectedMedicines = new StringBuilder("Selected Medicines:");
                for (CheckboxItem item : checkboxList) {
                    if (item.isChecked()) {
                        selectedMedicines.append(item.getName()).append(" ");
                    }
                }
                // Show the selected medicines with counts
                Toast.makeText(context, selectedMedicines.toString(), Toast.LENGTH_LONG).show();
            }
        });

        // Add cancel button
        builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss(); // Close the dialog
            }
        });

        // Show the dialog
        AlertDialog dialog = builder.create();
        dialog.show();
    }


    private void initializations() {
        getSupportActionBar().setDisplayHomeAsUpEnabled(true); // Show the back button
        getSupportActionBar().setHomeButtonEnabled(true); // This ensures the button is clickable

        etSymptoms = findViewById(R.id.etSymptoms);
        etDiagnosis = findViewById(R.id.etDiagnosis);
        etPrescription = findViewById(R.id.etPrescription);
        Intent intent = getIntent();

        email = intent.getStringExtra("email");

        checkboxList = new ArrayList<>();
        for (Medicine medicine : Constants.medicineList) {
            if (medicine.getCount() > 0) {
                checkboxList.add(new CheckboxItem(medicine.getMedicineName(), medicine.getId(), false, 0));
            }
        }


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