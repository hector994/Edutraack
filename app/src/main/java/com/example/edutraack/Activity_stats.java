package com.example.edutraack;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Activity_stats extends AppCompatActivity {

    TextView tvTotal, tvCompletadas, tvPorcentaje;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stats);

        tvTotal = findViewById(R.id.tvTotal);
        tvCompletadas = findViewById(R.id.tvCompletadas);
        tvPorcentaje = findViewById(R.id.tvPorcentaje);

        int total = Data.tasks.size();
        int done = 0;
        for (boolean c : Data.completed) if (c) done++;

        tvTotal.setText("Total tareas: " + total);
        tvCompletadas.setText("Completadas: " + done);

        int percent = (total == 0) ? 0 : (done * 100) / total;
        tvPorcentaje.setText("Porcentaje: " + percent + "%");
    }
}
