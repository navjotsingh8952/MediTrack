package com.projects.meditrack.patient;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;

import com.journeyapps.barcodescanner.BarcodeEncoder;
import com.projects.meditrack.R;
import com.projects.meditrack.models.HealthData;

import java.util.List;

public class HealthDataAdapter extends ArrayAdapter<HealthData> {

    private Context context;
    private List<HealthData> healthDataList;

    public HealthDataAdapter(Context context, List<HealthData> healthDataList) {
        super(context, R.layout.item_health_data, healthDataList);
        this.context = context;
        this.healthDataList = healthDataList;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_health_data, parent, false);
        }

        HealthData healthData = healthDataList.get(position);

        TextView symptoms = convertView.findViewById(R.id.symptoms);
        TextView diagnosis = convertView.findViewById(R.id.diagnosis);
        TextView prescription = convertView.findViewById(R.id.prescription);
        TextView createdAt = convertView.findViewById(R.id.createdAt);
        Button btnDispense = convertView.findViewById(R.id.btnDispense);
        // Set values
        symptoms.setText("Symptoms: " + healthData.getSymptoms());
        diagnosis.setText("Diagnosis: " + healthData.getDiagnosis());
        prescription.setText("Prescription: " + healthData.getPrescription());
        if (healthData.getMedicine().isEmpty()) {
            btnDispense.setVisibility(View.GONE);
        } else {
            btnDispense.setVisibility(View.VISIBLE);
        }
        // Format the date
        createdAt.setText("Created at: " + healthData.getCreatedAt());
        btnDispense.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showAlertDialog(healthData.getId(), healthData.getEmail());
            }
        });

        return convertView;
    }

    private void showAlertDialog(int id, String email) {
        // Create a LayoutInflater to inflate a custom layout
        LayoutInflater inflater = LayoutInflater.from(context);
        // Inflate the layout containing the image (create a custom layout XML if needed)
        // Here we just create an ImageView programmatically for demonstration
        ImageView imageView = new ImageView(context);


        try {
            // Create a BarcodeEncoder instance
            BarcodeEncoder barcodeEncoder = new BarcodeEncoder();
            String url = "https://codingprojects.help/medi-track/dispense.php?id=" + id + "&email=" + email;
            // Encode the text to a Bitmap QR code
            Bitmap bitmap = barcodeEncoder.encodeBitmap(url, com.google.zxing.BarcodeFormat.QR_CODE, 600, 600);

            // Set the generated QR code as the image source for the ImageView
            imageView.setImageBitmap(bitmap);
        } catch (Exception e) {
            e.printStackTrace();
        }
        // Create the AlertDialog
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setView(imageView) // Set the custom view with the image
                .create()
                .show();
    }
}
