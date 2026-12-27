package com.example.mediscan;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

import java.util.regex.Pattern;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class User_register extends AppCompatActivity {
    EditText name_btn, phone_btn, email_btn, password_btn;
    Button submit_btn;
    TextView loginnow;
    FirebaseAuth mAuth;
    ProgressBar progressBar;

    // Regular expression for very strong password validation
    private static final Pattern PASSWORD_PATTERN =
            Pattern.compile("^" +
                    "(?=.*[0-9])" +         // at least 1 digit
                    "(?=.*[a-z])" +         // at least 1 lower case letter
                    "(?=.*[A-Z])" +         // at least 1 upper case letter
                    "(?=.*[@#$%^&+=!])" +    // at least 1 special character
                    "(?=\\S+$)" +           // no white spaces
                    ".{8,}" +               // at least 8 characters
                    "$");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_register);  // Set the content view once

        // Initialize UI elements
        name_btn = findViewById(R.id.name_input);
        phone_btn = findViewById(R.id.phone_input);
        email_btn = findViewById(R.id.email_input);
        password_btn = findViewById(R.id.password_input);
        progressBar = findViewById(R.id.progressbar);
        submit_btn = findViewById(R.id.submit_button); // Initialize the submit button
        loginnow = findViewById(R.id.Loginnow);

        mAuth = FirebaseAuth.getInstance();
        EdgeToEdge.enable(this);

        loginnow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(User_register.this, User_login.class);
                startActivity(intent);
                finish();
            }
        });

        // Set the OnClickListener for the submit button
        submit_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String email, password, name, phone;
                progressBar.setVisibility(View.VISIBLE);

                email = String.valueOf(email_btn.getText());
                password = String.valueOf(password_btn.getText());
                phone = String.valueOf(phone_btn.getText());
                name = String.valueOf(name_btn.getText());

                if (TextUtils.isEmpty(email)) {
                    email_btn.setError("Email is required");
                    Toast.makeText(User_register.this, "Enter Email", Toast.LENGTH_SHORT).show();
                    progressBar.setVisibility(View.GONE);
                    return;
                }

                if (TextUtils.isEmpty(password)) {
                    password_btn.setError("Password is required");
                    Toast.makeText(User_register.this, "Enter Password", Toast.LENGTH_SHORT).show();
                    progressBar.setVisibility(View.GONE);
                    return;
                }

                // Validate password strength
                if (!isValidPassword(password)) {
                    password_btn.setError("Password too weak");
                    Toast.makeText(User_register.this, "Password must be at least 8 characters and include uppercase, lowercase, digit, and special character.", Toast.LENGTH_LONG).show();
                    progressBar.setVisibility(View.GONE);
                    return;
                }

                if (TextUtils.isEmpty(name)) {
                    name_btn.setError("Name is required");
                    Toast.makeText(User_register.this, "Enter Name", Toast.LENGTH_SHORT).show();
                    progressBar.setVisibility(View.GONE);
                    return;
                }

                if (TextUtils.isEmpty(phone)) {
                    phone_btn.setError("Phone is required");
                    Toast.makeText(User_register.this, "Enter Phone", Toast.LENGTH_SHORT).show();
                    progressBar.setVisibility(View.GONE);
                    return;
                }

                mAuth.createUserWithEmailAndPassword(email, password)
                        .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                            @Override
                            public void onComplete(@NonNull Task<AuthResult> task) {
                                progressBar.setVisibility(View.GONE);
                                if (task.isSuccessful()) {
                                    Toast.makeText(User_register.this, "Account Created", Toast.LENGTH_SHORT).show();
                                    new SweetAlertDialog(User_register.this, SweetAlertDialog.SUCCESS_TYPE)
                                            .setTitleText("Congratulations!")
                                            .setContentText("Account Created")
                                            .show();
                                } else {
                                    new SweetAlertDialog(User_register.this, SweetAlertDialog.ERROR_TYPE)
                                            .setTitleText("Error")
                                            .setContentText("Authentication failed.")
                                            .show();
                                    Toast.makeText(User_register.this, "Authentication failed.", Toast.LENGTH_SHORT).show();
                                }
                            }
                        });
            }
        });
    }

    // Method to validate the password
    private boolean isValidPassword(String password) {
        return PASSWORD_PATTERN.matcher(password).matches();
    }
}
