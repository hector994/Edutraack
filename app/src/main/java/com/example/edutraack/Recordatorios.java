package com.example.edutraack;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Recordatorios extends AppCompatActivity {

        EditText etReminder;
        Button btnSetReminder;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_recordatorios);

            etReminder = findViewById(R.id.etReminder);
            btnSetReminder = findViewById(R.id.btnSetReminder);

            btnSetReminder.setOnClickListener(v -> {
                Toast.makeText(this, "Recordatorio programado (demo)", Toast.LENGTH_LONG).show();
            });
        }
}
