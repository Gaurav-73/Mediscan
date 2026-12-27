package com.example.mediscan;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Distributor extends AppCompatActivity {

    ImageButton distributorscan,DistributorView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_distributor);
        distributorscan = findViewById(R.id.DistributorScan);
        DistributorView = findViewById(R.id.DistributorView);
      distributorscan.setOnClickListener(new View.OnClickListener() {
          @Override
          public void onClick(View v) {
              Intent intent = new Intent(Distributor.this, Distributor_scan.class);
              startActivity(intent);
          }
      });
        DistributorView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Distributor.this, Distributor_view.class);
                startActivity(intent);
            }

        });

    }
}