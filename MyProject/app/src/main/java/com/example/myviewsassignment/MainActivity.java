package com.example.myviewsassignment;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Submit Button identification
        Button submitBtn = findViewById(R.id.view20);

        // Toast message on button click using lambda
        submitBtn.setOnClickListener(v ->
                Toast.makeText(MainActivity.this, "20 Views Assignment Submitted!", Toast.LENGTH_LONG).show()
        );
    }
}