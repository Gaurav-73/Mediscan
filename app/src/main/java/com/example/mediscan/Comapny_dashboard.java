package com.example.mediscan;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

public class Comapny_dashboard extends AppCompatActivity {


        private FirebaseFirestore db;
        private FirebaseAuth mAuth;
        private ImageButton addMedicineButton, viewMedicinesButton, scanmedicine,addvendor;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_comapny_dashboard);

            db = FirebaseFirestore.getInstance();
            mAuth = FirebaseAuth.getInstance();
            scanmedicine = findViewById(R.id.scanmedicine);
            addMedicineButton = findViewById(R.id.addMedicineButton);
            viewMedicinesButton=findViewById(R.id.viewMedicine);
            addvendor = findViewById(R.id.Addvendor);

            addMedicineButton.setOnClickListener(view -> startActivity(new Intent(Comapny_dashboard.this, Company_AddMedicine.class)));
        scanmedicine.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        Intent intent = new Intent(Comapny_dashboard.this, Company_ScannerActivity.class);
        startActivity(intent);
    }
});
            addvendor.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(Comapny_dashboard.this, Company_AddVendor.class);
                    startActivity(intent);
                }
            });
            viewMedicinesButton.setOnClickListener(view -> {
                Intent intent = new Intent(Comapny_dashboard.this, Company_viewMedicine.class);
                startActivity(intent);
            });
        }
    }
