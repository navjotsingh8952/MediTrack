package com.projects.meditrack.patient;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.projects.meditrack.R;
import com.projects.meditrack.common.IotApiService;
import com.projects.meditrack.common.RetrofitClient;
import com.projects.meditrack.models.HealthData;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class HealthDataActivity extends AppCompatActivity {
    private final Context context = HealthDataActivity.this;
    private ListView listView;
    private HealthDataAdapter adapter;
    private List<HealthData> healthDataList;

    private String email;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_health_data);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true); // Show the back button
        getSupportActionBar().setHomeButtonEnabled(true); // This ensures the button is clickable
        listView = findViewById(R.id.listView);
        email = getIntent().getStringExtra("email");
        getHealthData();

    }

    private void getHealthData() {
        IotApiService apiService = RetrofitClient.getIotApiService();
        apiService.gatHealthData(email).enqueue(new Callback<List<HealthData>>() {
            @Override
            public void onResponse(Call<List<HealthData>> call, Response<List<HealthData>> response) {
                healthDataList = response.body();

                Log.d("TAG", "onResponse: " + healthDataList);

                adapter = new HealthDataAdapter(context, healthDataList);
                listView.setAdapter(adapter);
            }

            @Override
            public void onFailure(Call<List<HealthData>> call, Throwable t) {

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