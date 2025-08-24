package com.example.sqlite;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class SubmissionsActivity extends AppCompatActivity {

    DatabaseHelper db;
    RecyclerView recyclerView;
    ImageButton btnBack;
    Button btnDeleteAll;
    SubmissionAdapter adapter;
    List<Submission> submissions;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_submissions);

        db = new DatabaseHelper(this);

        recyclerView = findViewById(R.id.recyclerViewSubmissions);
        btnBack = findViewById(R.id.btnBack);
        btnDeleteAll = findViewById(R.id.btnDeleteAll);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        loadSubmissions();

        btnBack.setOnClickListener(v -> finish());

        btnDeleteAll.setOnClickListener(v -> {
            db.deleteAllSubmissions();
            submissions.clear();
            adapter.notifyDataSetChanged();
        });
    }

    private void loadSubmissions() {
        submissions = db.getAllSubmissionsList();
        adapter = new SubmissionAdapter(this, submissions, db);
        recyclerView.setAdapter(adapter);
    }
}
