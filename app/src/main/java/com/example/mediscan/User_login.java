package com.example.mediscan;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class User_login extends AppCompatActivity {
    EditText email_btn,password_btn;
    Button login_btn;
    FirebaseAuth mAuth;
    TextView Registernow,resetpassword1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Set the content view first
        setContentView(R.layout.activity_user_login);

        // Now initialize the views
        email_btn = findViewById(R.id.email_login);
        password_btn = findViewById(R.id.password_input);
        login_btn = findViewById(R.id.login_button1);
        Registernow = findViewById(R.id.registernow1);
        resetpassword1 = findViewById(R.id.resetpass);
        mAuth = FirebaseAuth.getInstance();

        // Proceed with the rest of your logic
        EdgeToEdge.enable(this);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.Student_login), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        login_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email1 = email_btn.getText().toString();
                String password1 = password_btn.getText().toString();
                if(TextUtils.isEmpty(email1)) {
                    email_btn.setError("Email is required");
                    Toast.makeText(User_login.this,"Enter Email",Toast.LENGTH_SHORT).show();
                    return;
                }
                if(TextUtils.isEmpty(password1)) {
                    password_btn.setError("Password is required");
                    Toast.makeText(User_login.this,"Enter Password",Toast.LENGTH_SHORT).show();
                    return;
                }
                mAuth.signInWithEmailAndPassword(email1, password1)
                        .addOnCompleteListener( new OnCompleteListener<AuthResult>() {
                            @Override
                            public void onComplete(@NonNull Task<AuthResult> task) {
                                if (task.isSuccessful()) {
                                    // Sign in success, update UI with the signed-in user's information


                                    Toast.makeText(User_login.this,"Success",Toast.LENGTH_SHORT).show();
                                    Intent intent = new Intent(User_login.this, User.class);
                                    startActivity(intent);

                                    finish();
                                } else {
                                    // If sign in fails, display a message to the user.
                                    new SweetAlertDialog(User_login.this, SweetAlertDialog.ERROR_TYPE)
                                            .setTitleText("Error")
                                            .setContentText("Authentication failed.").show();
                                    Toast.makeText(User_login.this, "Authentication failed.",
                                            Toast.LENGTH_SHORT).show();

                                }
                            }
                        });


            }
        });

        Registernow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(User_login.this, User_register.class);
                startActivity(intent);
                Toast.makeText(User_login.this, "Success", Toast.LENGTH_SHORT).show();
            }
        });
        resetpassword1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email1 = email_btn.getText().toString();
                if(TextUtils.isEmpty(email1)) {
                    email_btn.setError("Email is required");
                    Toast.makeText(User_login.this,"Enter Email",Toast.LENGTH_SHORT).show();
                    return;
                }
                mAuth.sendPasswordResetEmail(email1).addOnSuccessListener(new OnSuccessListener<Void>() {
                    @Override
                    public void onSuccess(Void unused) {
                        new SweetAlertDialog(User_login.this, SweetAlertDialog.SUCCESS_TYPE)
                                .setTitleText("Success")
                                .setContentText("Password Reset link sent to email"   ).show();

                    }
                });

            }
        });
    }}
