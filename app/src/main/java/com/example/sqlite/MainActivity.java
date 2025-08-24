package com.example.sqlite;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etName, etEmail, etPhone, etSubject, etMessage;
    Button btnSubmit, btnViewSubmissions, btnReset;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize DatabaseHelper
        dbHelper = new DatabaseHelper(this);

        // Bind views
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        etSubject = findViewById(R.id.etSubject);
        etMessage = findViewById(R.id.etMessage);
        btnSubmit = findViewById(R.id.btnSubmit);
        btnViewSubmissions = findViewById(R.id.btnViewSubmissions);
        btnReset = findViewById(R.id.btnReset);

        // Submit button
        btnSubmit.setOnClickListener(v -> saveSubmission());

        // View submissions button
        btnViewSubmissions.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SubmissionsActivity.class);
            startActivity(intent);
        });

        // Reset button
        btnReset.setOnClickListener(v -> clearFieldsWithToast());
    }

    private void saveSubmission() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String subject = etSubject.getText().toString().trim();
        String message = etMessage.getText().toString().trim();

        // Validation
        if (TextUtils.isEmpty(name)) {
            etName.setError("Name is required");
            return;
        }
        if (TextUtils.isEmpty(email) || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Valid email is required");
            return;
        }
        if (TextUtils.isEmpty(phone) || !phone.matches("\\d{7,15}")) {
            etPhone.setError("Valid phone number (7-15 digits) required");
            return;
        }
        if (TextUtils.isEmpty(subject)) {
            etSubject.setError("Subject is required");
            return;
        }
        if (TextUtils.isEmpty(message)) {
            etMessage.setError("Message is required");
            return;
        }

        // Save to SQLite
        long id = dbHelper.insertSubmission(name, email, phone, subject, message);
        if (id != -1) {
            Toast.makeText(this, "Submission saved!", Toast.LENGTH_SHORT).show();
            clearFields();
        } else {
            Toast.makeText(this, "Error saving submission", Toast.LENGTH_SHORT).show();
        }
    }

    // Clears all input fields
    private void clearFields() {
        etName.setText("");
        etEmail.setText("");
        etPhone.setText("");
        etSubject.setText("");
        etMessage.setText("");
    }

    // Clears all fields + shows a toast
    private void clearFieldsWithToast() {
        clearFields();
        Toast.makeText(this, "Form cleared", Toast.LENGTH_SHORT).show();
    }
}
