package com.example.edutraack;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class SubjectsActivity extends AppCompatActivity {

    EditText etSubject;
    Button btnAddSubject;
    RecyclerView recyclerSubjects;

    ArrayList<String> subjects = new ArrayList<>();
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_materias);

        etSubject = findViewById(R.id.etSubject);
        btnAddSubject = findViewById(R.id.btnAddSubject);
        recyclerSubjects = findViewById(R.id.recyclerSubjects);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, subjects);
        recyclerSubjects.setLayoutManager(new LinearLayoutManager(this));

        btnAddSubject.setOnClickListener(v -> {
            String s = etSubject.getText().toString().trim();
            if (!s.isEmpty()) {
                subjects.add(s);
                recyclerSubjects.setAdapter(new SimpleSubjectAdapter(subjects));
                etSubject.setText("");
            }
        });
    }
}
