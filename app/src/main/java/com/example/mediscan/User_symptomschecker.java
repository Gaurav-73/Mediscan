package com.example.mediscan;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.HashMap;
import java.util.Map;

public class User_symptomschecker extends AppCompatActivity {

    private Spinner spinnerSymptoms;
    private TextView textMedicineName, textDescription, textSideEffects, textDosage;

    private final Map<String, Medicine> symptomsToMedicines = new HashMap<String, Medicine>() {{
        put("Select a symptom", null);
        put("Fever", new Medicine("Paracetamol or Febric plus", "Reduces fever and mild pain", "May cause nausea, rash, liver damage", "Take 1 tablet every 6-8 hours"));
        put("Cold", new Medicine("Cetirizine", "Relieves cold and allergies", "Drowsiness, dry mouth", "Take 1 tablet daily"));
        put("Cough", new Medicine("Dextromethorphan", "Suppresses dry cough", "Drowsiness, dizziness", "Take 10ml syrup every 6-8 hours"));
        put("Headache", new Medicine("Ibuprofen", "Relieves pain and inflammation", "Stomach pain, heartburn", "Take 1 tablet every 8 hours"));
        put("Stomach pain", new Medicine("Pantoprazole", "Reduces stomach acid", "Headache, nausea", "Take 1 tablet before meals daily"));
        put("Allergy", new Medicine("Loratadine", "Treats allergies", "Drowsiness, dry mouth", "Take 1 tablet daily"));
        put("Diarrhea", new Medicine("Loperamide", "Stops diarrhea", "Constipation, dizziness", "Take 2 capsules initially, then 1 after each loose stool"));
        put("Vomiting", new Medicine("Ondansetron", "Prevents nausea and vomiting", "Headache, fatigue", "Take 1 tablet 30 minutes before meals"));
        put("Acidity", new Medicine("Ranitidine", "Relieves acidity and heartburn", "Headache, stomach pain", "Take 1 tablet before meals"));
        put("Muscle pain", new Medicine("Diclofenac", "Reduces muscle pain", "Stomach upset, dizziness", "Take 1 tablet every 8 hours"));
    }};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_symptomschecker);

        spinnerSymptoms = findViewById(R.id.spinnerSymptoms);
        textMedicineName = findViewById(R.id.textMedicineName);
        textDescription = findViewById(R.id.textDescription);
        textSideEffects = findViewById(R.id.textSideEffects);
        textDosage = findViewById(R.id.textDosage);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                symptomsToMedicines.keySet().toArray(new String[0])
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSymptoms.setAdapter(adapter);

        spinnerSymptoms.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedSymptom = parent.getItemAtPosition(position).toString();
                displayMedicineDetails(selectedSymptom);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Do nothing
            }
        });
    }

    private void displayMedicineDetails(String symptom) {
        Medicine medicine = symptomsToMedicines.get(symptom);

        if (medicine != null) {
            textMedicineName.setText("Name: " + medicine.getName());
            textDescription.setText("Description: " + medicine.getDescription());
            textSideEffects.setText("Side Effects: " + medicine.getSideEffects());
            textDosage.setText("Dosage: " + medicine.getDosage());
        } else {
            textMedicineName.setText("");
            textDescription.setText("");
            textSideEffects.setText("");
            textDosage.setText("");
        }
    }

    public static class Medicine {
        private final String name;
        private final String description;
        private final String sideEffects;
        private final String dosage;

        public Medicine(String name, String description, String sideEffects, String dosage) {
            this.name = name;
            this.description = description;
            this.sideEffects = sideEffects;
            this.dosage = dosage;
        }

        public String getName() {
            return name;
        }

        public String getDescription() {
            return description;
        }

        public String getSideEffects() {
            return sideEffects;
        }

        public String getDosage() {
            return dosage;
        }
    }
}
