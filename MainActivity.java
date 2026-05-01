package com.example.cropmanage;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    EditText email, password;
    Button loginBtn, registerBtn, exitBtn;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        loginBtn = findViewById(R.id.Login);
        registerBtn = findViewById(R.id.NewRegister);
        exitBtn = findViewById(R.id.Exit);

        db = new DatabaseHelper(this);

        loginBtn.setOnClickListener(v -> {
            String user = email.getText().toString();
            String pass = password.getText().toString();
            if (db.checkUser(user, pass)) {
                startActivity(new Intent(MainActivity.this, HomeActivity.class));
                finish();
            } else {
                Toast.makeText(MainActivity.this, "Invalid Credentials", Toast.LENGTH_SHORT).show();
            }
        });

        registerBtn.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, RegisterActivity.class));
        });

        exitBtn.setOnClickListener(v -> finishAffinity());
    }
}
