package com.example.mediscan;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.zxing.integration.android.IntentIntegrator;
import com.google.zxing.integration.android.IntentResult;

public class Distributor_scan extends AppCompatActivity {

    private TextView txtMedicineInfo;
    private ImageButton btnScan;
    private FirebaseFirestore firestore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_distributor_scan);

        // Initialize Firestore
        firestore = FirebaseFirestore.getInstance();

        // Initialize UI components
        txtMedicineInfo = findViewById(R.id.txtMedicineInfo1);
        btnScan = findViewById(R.id.btnScan1);

        // Handle scan button click
        btnScan.setOnClickListener(v -> {
            IntentIntegrator integrator = new IntentIntegrator(this);
            integrator.setDesiredBarcodeFormats(IntentIntegrator.QR_CODE);
            integrator.setPrompt("Scan a QR Code");
            integrator.setCameraId(0);
            integrator.setBeepEnabled(false);
            integrator.setBarcodeImageEnabled(true);
            integrator.initiateScan();
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        IntentResult result = IntentIntegrator.parseActivityResult(requestCode, resultCode, data);
        if (result != null) {
            if (result.getContents() == null) {
                Toast.makeText(this, "Cancelled", Toast.LENGTH_LONG).show();
            } else {
                String qrData = result.getContents();
                fetchMedicineInfo(qrData);
            }
        } else {
            super.onActivityResult(requestCode, resultCode, data);
        }
    }

    // Function to fetch medicine information from Firestore
    private void fetchMedicineInfo(String qrData) {
        // Validate QR format (Example format: MedicineName | Manufacturer | ExpiryDate)
        String[] dataParts = qrData.split(" \\| ");
        if (dataParts.length != 3) {
            Toast.makeText(this, "Invalid QR code format.", Toast.LENGTH_SHORT).show();
            return;
        }

        String medicineName = dataParts[0];
        String manufacturerName = dataParts[1];
        String expiryDate = dataParts[2];

        // Fetch the medicine document
        firestore.collection("medicines").whereEqualTo("name", medicineName)
                .whereEqualTo("manufacturer", manufacturerName)
                .whereEqualTo("expiryDate", expiryDate)
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    if (!queryDocumentSnapshots.isEmpty()) {

                        DocumentSnapshot documentSnapshot = queryDocumentSnapshots.getDocuments().get(0);
                        documentSnapshot.getReference().update("Distributorscan", "True")
                                .addOnSuccessListener(aVoid -> {
                                    Toast.makeText(this, "Distributor scan marked as True", Toast.LENGTH_SHORT).show();
                                })
                                .addOnFailureListener(e -> {
                                    Toast.makeText(this, "Error updating Company scan", Toast.LENGTH_SHORT).show();
                                });

                        String name = documentSnapshot.getString("name");
                        String manufacturer = documentSnapshot.getString("manufacturer");
                        String expiry = documentSnapshot.getString("expiryDate");
                        String companyScan = documentSnapshot.getString("Companyscan");
                        String distributorScan = documentSnapshot.getString("Distributorscan");
                        String dealerScan = documentSnapshot.getString("Dealerscan");

                        String displayInfo = "Medicine Name: " + name + "\n" +
                                "Manufacturer : " + manufacturer + "\n" +
                                "Expiry Date : " + expiry +"\n" +
                                "Company Scan : " + companyScan + "\n" +
                                "Distributor Scan : " + distributorScan +"\n" +
                                "Dealer Scan :" + dealerScan;


                        txtMedicineInfo.setText(displayInfo);
                        txtMedicineInfo.setVisibility(View.VISIBLE);
                    } else {
                        Toast.makeText(this, "Medicine not found", Toast.LENGTH_SHORT).show();
                    }
                })
                .addOnFailureListener(e -> Toast.makeText(this, "Error fetching medicine data", Toast.LENGTH_SHORT).show());
    }
}
