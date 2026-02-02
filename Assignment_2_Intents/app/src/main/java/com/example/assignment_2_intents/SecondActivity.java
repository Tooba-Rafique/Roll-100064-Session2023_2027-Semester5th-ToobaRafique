package com.example.assignment_2_intents;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_second);

        // 2. Phir XML mein mojud TextView ko find karein
        TextView tv = findViewById(R.id.textViewReceivedData);

        // 3. Intent se data nikal kar TextView mein dikhayein
        String data = getIntent().getStringExtra("message");
        if (data != null) {
            tv.setText("Success! Data from Main: " + data);
        }
    }
}