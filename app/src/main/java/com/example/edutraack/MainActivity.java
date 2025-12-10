package com.example.edutraack;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView listView;
    TaskAdapter taskAdapter;


    EditText etTask;
    Button btnAdd, btnStats, btnSubjects, btnReminders;
    RecyclerView recycler;
    ProgressBar progressBar;
    TextView tvProgress;

    ArrayList<String> tasks = new ArrayList<>();
    ArrayList<Boolean> completed = new ArrayList<>();

    TaskAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etTask = findViewById(R.id.etTask);
        btnAdd = findViewById(R.id.btnAdd);
        btnStats = findViewById(R.id.btnStats);
        btnSubjects = findViewById(R.id.btnSubjects);
        btnReminders = findViewById(R.id.btnReminders);

        recycler = findViewById(R.id.recyclerTasks);
        progressBar = findViewById(R.id.progressBar);
        tvProgress = findViewById(R.id.tvProgress);

        recycler.setLayoutManager(new LinearLayoutManager(this));
        adapter = new TaskAdapter(this, tasks, completed);
        recycler.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> addTask());
        btnStats.setOnClickListener(v -> startActivity(new Intent(this, StatsActivity.class)));
        btnSubjects.setOnClickListener(v -> startActivity(new Intent(this, SubjectsActivity.class)));
        btnReminders.setOnClickListener(v -> startActivity(new Intent(this, RemindersActivity.class)));
    }

    private void addTask() {
        String t = etTask.getText().toString().trim();
        if (t.isEmpty()) return;

        tasks.add(t);
        completed.add(false);
        adapter.notifyDataSetChanged();
        etTask.setText("");

        updateProgress();
    }

    private void updateProgress() {
        int total = completed.size();
        if (total == 0) {
            progressBar.setProgress(0);
            tvProgress.setText("Progreso: 0%");
            return;
        }
        int done = 0;
        for (boolean c : completed) if (c) done++;

        int percent = (done * 100) / total;
        progressBar.setProgress(percent);
        tvProgress.setText("Progreso: " + percent + "%");
    }
}
