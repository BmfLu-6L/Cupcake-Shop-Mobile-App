package com.example.thecupcakeshoppe;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnSignUp, btnSignIn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnSignIn = findViewById(R.id.btnSignIn);
        btnSignUp = findViewById(R.id.btnSignUp);

        btnSignIn.setOnClickListener((view) -> {
            Intent SignIn = new Intent(MainActivity.this,LoginActivity.class);
            startActivity(SignIn);
        });

        btnSignUp.setOnClickListener((view) -> {
            Intent SignUp = new Intent(MainActivity.this,RegistrationActivity.class);
            startActivity(SignUp);
        });


    }
}