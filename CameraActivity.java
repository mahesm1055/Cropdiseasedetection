package com.example.cropmanage;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Toast;

public class CameraActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_camera);

        // Simulate image select or capture:
        Toast.makeText(this, "Disease Detected: Example message", Toast.LENGTH_LONG).show();
    }
}
