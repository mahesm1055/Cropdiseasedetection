package com.example.cropmanage;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;

public class HomeActivity extends AppCompatActivity {

    ImageView cameraBtn, profileBtn, timeBtn, searchBtn, helpBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        cameraBtn = findViewById(R.id.imageView15);   // Camera icon
        profileBtn = findViewById(R.id.imageView16);  // Profile icon
        timeBtn = findViewById(R.id.imageView6);      // Time icon
        searchBtn = findViewById(R.id.imageView);     // Search icon
        helpBtn = findViewById(R.id.imageViewHelp);   // Help icon

        cameraBtn.setOnClickListener(v ->
                startActivity(new Intent(this, CameraActivity.class)));

        profileBtn.setOnClickListener(v ->
                startActivity(new Intent(this, ProfileActivity.class)));

        timeBtn.setOnClickListener(v ->
                startActivity(new Intent(this, TimeActivity.class)));

        searchBtn.setOnClickListener(v ->
                startActivity(new Intent(this, SearchActivity.class)));

        helpBtn.setOnClickListener(v ->
                startActivity(new Intent(this, HelpActivity.class)));
    }
}
