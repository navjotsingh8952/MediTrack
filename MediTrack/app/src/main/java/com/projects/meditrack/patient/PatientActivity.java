package com.projects.meditrack.patient;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.projects.meditrack.R;
import com.projects.meditrack.common.Constants;
import com.projects.meditrack.common.IotApiService;
import com.projects.meditrack.common.RetrofitClient;
import com.projects.meditrack.login.LoginActivity;
import com.projects.meditrack.models.HealthData;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class PatientActivity extends AppCompatActivity {
    private final Context context = PatientActivity.this;
    private ListView listView;
    private HealthDataAdapter adapter;
    private List<HealthData> healthDataList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patient);
        listView = findViewById(R.id.listView);
        getHealthData();

    }

    private void getHealthData() {
        IotApiService apiService = RetrofitClient.getIotApiService();
        apiService.gatHealthData(Constants.email).enqueue(new Callback<List<HealthData>>() {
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
            editor.putBoolean("isLoggedIn", false);
            editor.apply();

            Intent intent = new Intent(context, LoginActivity.class);
            startActivity(intent);
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

}