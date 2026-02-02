package com.example.assignment_2_intents;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Activity to Activity using EXTRA flavor
        findViewById(R.id.btnActivity).setOnClickListener(v -> {
            Intent intent = new Intent(this, SecondActivity.class);
            intent.putExtra("message", "Data sent from Main Activity"); // EXTRA flavor
            startActivity(intent);
        });

        // 2. Activity to Service using FLAG flavor
        findViewById(R.id.btnService).setOnClickListener(v -> {
            Intent intent = new Intent(this, MyBackgroundService.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK); // FLAG flavor
            startService(intent);
        });

        // 3. Activity to System App using ACTION and DATA flavors
        findViewById(R.id.btnSystem).setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW); // ACTION flavor
            intent.setData(Uri.parse("https://www.google.com")); // DATA flavor
            startActivity(intent);
        });

        // 4. Activity to Other App using CATEGORY flavor
        findViewById(R.id.btnOtherApp).setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_MAIN);
            intent.addCategory(Intent.CATEGORY_APP_CONTACTS); // CATEGORY flavor
            startActivity(intent);
        });

        // 5. Activity to Broadcast
        findViewById(R.id.btnBroadcast).setOnClickListener(v -> {
            Intent intent = new Intent("com.example.assignment_2_intents.CUSTOM_SIGNAL");
            sendBroadcast(intent); // Broadcast
            Toast.makeText(this, "Broadcast Signal Sent", Toast.LENGTH_SHORT).show();
        });
    }
}