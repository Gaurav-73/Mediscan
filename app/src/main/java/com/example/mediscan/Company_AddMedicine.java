package com.example.mediscan;

import android.app.DatePickerDialog;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Environment;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;

import java.io.File;
import java.io.FileOutputStream;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

public class Company_AddMedicine extends AppCompatActivity {
    private FirebaseFirestore db;
    private EditText medicineName, manufacturerName, expiryDate;
    private Bitmap qrcodeBitmap;
    ImageButton downloadButton;
    ImageButton addMedicineButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_company_add_medicine);

        db = FirebaseFirestore.getInstance();
        medicineName = findViewById(R.id.medicineName);
        manufacturerName = findViewById(R.id.manufacturerName);
        downloadButton = findViewById(R.id.downloadButton);
        expiryDate = findViewById(R.id.expiryDate);
        addMedicineButton = findViewById(R.id.addMedicineButton);
        downloadButton.setOnClickListener(view -> downloadQRCode());
        addMedicineButton.setOnClickListener(view -> addMedicine());
        expiryDate.setOnClickListener(view -> showDatePickerDialog());
    }
    private void showDatePickerDialog() {
        // Get the current date
        final Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        // Create a date picker dialog
        DatePickerDialog datePickerDialog = new DatePickerDialog(
                Company_AddMedicine.this,
                (view, year1, month1, dayOfMonth) -> {
                    // Format the date as "YYYY-MM-DD"
                    String selectedDate = year1 + "-" + (month1 + 1) + "-" + dayOfMonth;
                    expiryDate.setText(selectedDate); // Set the selected date in the EditText
                },
                year, month, day);

        // Show the dialog
        datePickerDialog.show();
    }

    private void addMedicine() {
        String name = medicineName.getText().toString();
        String manufacturer = manufacturerName.getText().toString();
        String expiry = expiryDate.getText().toString();

        Map<String, Object> medicine = new HashMap<>();
        medicine.put("name", name);
        medicine.put("manufacturer", manufacturer);
        medicine.put("expiryDate", expiry);
        medicine.put("Companyscan","False");
        medicine.put("Distributorscan","False");
        medicine.put("Dealerscan","False");

        db.collection("medicines")
                .add(medicine)
                .addOnSuccessListener(documentReference -> {
                    generateQRCode(name, manufacturer, expiry);  // Call to generate QR after adding the medicine
                    Toast.makeText(Company_AddMedicine.this, "Medicine added!", Toast.LENGTH_SHORT).show();
                })
                .addOnFailureListener(e -> Toast.makeText(Company_AddMedicine.this, "Error adding medicine", Toast.LENGTH_SHORT).show());
    }

    private void generateQRCode(String name, String manufacturer, String expiry) {
        String qrData = name + " | " + manufacturer + " | " + expiry;
        qrcodeBitmap = generateQRCodeBitmap(qrData);  // Set qrcodeBitmap here
        ImageView qrImageView = findViewById(R.id.qrCodeImageView);
        qrImageView.setImageBitmap(qrcodeBitmap);
    }


    private Bitmap generateQRCodeBitmap(String data) {
        try {
            BitMatrix bitMatrix = new MultiFormatWriter().encode(data, BarcodeFormat.QR_CODE, 200, 200);
            int width = bitMatrix.getWidth();
            int height = bitMatrix.getHeight();
            Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.RGB_565);

            for (int x = 0; x < width; x++) {
                for (int y = 0; y < height; y++) {
                    bitmap.setPixel(x, y, bitMatrix.get(x, y) ? Color.BLACK : Color.WHITE);
                }
            }
            return bitmap;
        } catch (WriterException e) {
            e.printStackTrace();
            return null;
        }
    }
    private void downloadQRCode() {
        if (qrcodeBitmap == null) {
            Toast.makeText(this, "QR code not generated", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            // Create the "FakeMedicine" folder in the Downloads directory
            File downloadsDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
            File fakeMedicineDir = new File(downloadsDir, "FakeMedicine");
            if (!fakeMedicineDir.exists()) {
                fakeMedicineDir.mkdirs(); // Create the folder if it doesn't exist
            }

            // Create the file within the "FakeMedicine" folder
            File file = new File(fakeMedicineDir, "qr_code_" + System.currentTimeMillis() + ".png");
            FileOutputStream outputStream = new FileOutputStream(file);

            // Compress and write the QR code bitmap to the file
            qrcodeBitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStream);
            outputStream.flush();
            outputStream.close();

            // Notify the user of the successful download
            Toast.makeText(this, "QR code downloaded to: " + file.getAbsolutePath(), Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Error downloading QR code", Toast.LENGTH_SHORT).show();
        }
    }


}
