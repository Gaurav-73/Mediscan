package com.example.mediscan;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;

import java.util.ArrayList;
import java.util.List;

public class Company_viewMedicine extends AppCompatActivity implements MedicineAdapter.OnMedicineClickListener, MedicineAdapter.OnMedicineLongClickListener {

    private RecyclerView recyclerView;
    private MedicineAdapter adapter;
    private FirebaseFirestore firestore;
    private List<Medicine> medicineList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_company_view_medicine);

        recyclerView = findViewById(R.id.recyclerViewMedicines);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setHasFixedSize(true);

        firestore = FirebaseFirestore.getInstance();
        medicineList = new ArrayList<>();

        // Initialize the adapter with both click and long-click listeners
        adapter = new MedicineAdapter(medicineList, this, this);
        recyclerView.setAdapter(adapter);

        // Load medicines from Firestore
        loadMedicines();
    }

    private void loadMedicines() {
        firestore.collection("medicines")
                .orderBy("name", Query.Direction.ASCENDING)
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful() && task.getResult() != null) {
                        for (DocumentSnapshot document : task.getResult()) {
                            Medicine medicine = document.toObject(Medicine.class);
                            if (medicine != null) {
                                // Set the Firestore document ID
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

    @Override
    public void onMedicineClick(int position) {
        if (position >= 0 && position < medicineList.size()) {
            Medicine medicine = medicineList.get(position);
            if (medicine != null) {
                // Display the clicked medicine name (or perform any action you need)
                Toast.makeText(this, "Clicked: " + medicine.getName(), Toast.LENGTH_SHORT).show();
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
                // Show confirmation dialog for deletion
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
