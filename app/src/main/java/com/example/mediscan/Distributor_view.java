package com.example.mediscan;

import android.os.Bundle;
import android.util.Log;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class Distributor_view extends AppCompatActivity implements MedicineAdapter.OnMedicineClickListener, MedicineAdapter.OnMedicineLongClickListener {

    private RecyclerView recyclerView;
    private MedicineAdapter adapter;
    private FirebaseFirestore firestore;
    private List<Medicine> medicineList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_distributor_view);

        recyclerView = findViewById(R.id.recyclerViewMedicines);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setHasFixedSize(true);

        firestore = FirebaseFirestore.getInstance();
        medicineList = new ArrayList<>();

        adapter = new MedicineAdapter(medicineList, this, this);
        recyclerView.setAdapter(adapter);

        // Load all medicines by default
        loadMedicines();

        // Expired button functionality
        ImageButton btnExpired = findViewById(R.id.btnExpired1);
        btnExpired.setOnClickListener(v -> loadExpiredMedicines());
    }

    private void loadMedicines() {
        medicineList.clear(); // Clear the current list

        firestore.collection("medicines")
                .orderBy("name", Query.Direction.ASCENDING)
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful() && task.getResult() != null) {
                        for (DocumentSnapshot document : task.getResult()) {
                            Medicine medicine = document.toObject(Medicine.class);
                            if (medicine != null) {
                                medicine.setId(document.getId());
                                medicineList.add(medicine);
                            }
                        }
                        adapter.notifyDataSetChanged();
                    } else {
                        Log.e("LoadMedicines", "Error loading medicines: " + task.getException());
                        Toast.makeText(this, "Failed to load medicines", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void loadExpiredMedicines() {
        medicineList.clear(); // Clear the current list

        // Get today's date
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        String todayDate = dateFormat.format(new Date());

        firestore.collection("medicines")
                .whereLessThan("expiryDate", todayDate) // Filter by expiry date
                .orderBy("expiryDate", Query.Direction.ASCENDING)
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful() && task.getResult() != null) {
                        for (DocumentSnapshot document : task.getResult()) {
                            Medicine medicine = document.toObject(Medicine.class);
                            if (medicine != null) {
                                medicine.setId(document.getId());
                                medicineList.add(medicine);
                            }
                        }
                        adapter.notifyDataSetChanged();
                    } else {
                        Log.e("LoadExpired", "Error loading expired medicines: " + task.getException());
                        Toast.makeText(this, "Failed to load expired medicines", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    @Override
    public void onMedicineClick(int position) {
        if (position >= 0 && position < medicineList.size()) {
            Medicine medicine = medicineList.get(position);
            if (medicine != null) {
                new AlertDialog.Builder(this)
                        .setTitle("Return Medicine")
                        .setMessage("Do you want to return this medicine?")

                        .setPositiveButton("Yes", (dialog, which) -> {
                            Toast.makeText(this, "Medicine marked for return: " + medicine.getName(), Toast.LENGTH_SHORT).show();
                            deleteMedicine(medicine);
                        })
                        .setNegativeButton("No", null)
                        .show();
            }
        } else {
            Toast.makeText(this, "Invalid position", Toast.LENGTH_SHORT).show();
        }
    }


    @Override
    public void onMedicineLongClick(int position) {
        if (position >= 0 && position < medicineList.size()) {
            Medicine medicine = medicineList.get(position);
            if (medicine != null) {
                new AlertDialog.Builder(this)
                        .setTitle("Delete Medicine")
                        .setMessage("Are you sure you want to delete this medicine?")
                        .setPositiveButton("Yes", (dialog, which) -> deleteMedicine(medicine))
                        .setNegativeButton("No", null)
                        .show();
            }
        }
    }


    private void deleteMedicine(Medicine medicine) {
        firestore.collection("medicines").document(medicine.getId())
                .delete()
                .addOnSuccessListener(unused -> {
                    Toast.makeText(this, "Medicine deleted successfully", Toast.LENGTH_SHORT).show();
                    medicineList.remove(medicine);
                    adapter.notifyDataSetChanged();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Failed to delete medicine", Toast.LENGTH_SHORT).show();
                });
    }
}
