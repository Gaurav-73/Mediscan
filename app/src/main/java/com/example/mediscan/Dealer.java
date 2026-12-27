package com.example.mediscan;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Dealer extends AppCompatActivity {

    ImageButton distributorscan,DistributorView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dealer);
        distributorscan = findViewById(R.id.DealerScan);
        DistributorView = findViewById(R.id.DealerView);
        distributorscan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Dealer.this, Dealer_Scan.class);
                startActivity(intent);
            }
        });
        DistributorView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Dealer.this, Dealer_View.class);
                startActivity(intent);
            }

        });

    }
}