package com.example.javaandroidapp;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

/**
 * Main screen demonstrating SQLite database connectivity (Insert, View, Update, Delete).
 */
public class MainActivity extends AppCompatActivity {

    private EditText etId;
    private EditText etName;
    private EditText etEmail;
    private TextView tvCount;

    private DatabaseHelper dbHelper;
    private StudentAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DatabaseHelper(this);

        etId = findViewById(R.id.etId);
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        tvCount = findViewById(R.id.tvCount);

        Button btnInsert = findViewById(R.id.btnInsert);
        Button btnView = findViewById(R.id.btnView);
        Button btnUpdate = findViewById(R.id.btnUpdate);
        Button btnDelete = findViewById(R.id.btnDelete);

        RecyclerView rvStudents = findViewById(R.id.rvStudents);
        rvStudents.setLayoutManager(new LinearLayoutManager(this));
        adapter = new StudentAdapter(student -> {
            etId.setText(String.valueOf(student.id));
            etName.setText(student.name);
            etEmail.setText(student.email);
        });
        rvStudents.setAdapter(adapter);

        btnInsert.setOnClickListener(v -> insertRecord());
        btnView.setOnClickListener(v -> loadRecords());
        btnUpdate.setOnClickListener(v -> updateRecord());
        btnDelete.setOnClickListener(v -> deleteRecord());

        loadRecords();
    }

    private void insertRecord() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();

        if (TextUtils.isEmpty(name) || TextUtils.isEmpty(email)) {
            Toast.makeText(this, "Please enter Name and Email", Toast.LENGTH_SHORT).show();
            return;
        }

        long id = dbHelper.insertStudent(name, email);
        if (id != -1) {
            Toast.makeText(this, "Inserted (ID: " + id + ")", Toast.LENGTH_SHORT).show();
            clearInputs();
            loadRecords();
        } else {
            Toast.makeText(this, "Insert failed", Toast.LENGTH_SHORT).show();
        }
    }

    private void updateRecord() {
        Integer id = parseId();
        if (id == null) {
            return;
        }

        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        if (TextUtils.isEmpty(name) || TextUtils.isEmpty(email)) {
            Toast.makeText(this, "Please enter Name and Email", Toast.LENGTH_SHORT).show();
            return;
        }

        int rows = dbHelper.updateStudent(id, name, email);
        if (rows > 0) {
            Toast.makeText(this, "Updated ID " + id, Toast.LENGTH_SHORT).show();
            clearInputs();
            loadRecords();
        } else {
            Toast.makeText(this, "No record found with ID " + id, Toast.LENGTH_SHORT).show();
        }
    }

    private void deleteRecord() {
        Integer id = parseId();
        if (id == null) {
            return;
        }

        int rows = dbHelper.deleteStudent(id);
        if (rows > 0) {
            Toast.makeText(this, "Deleted ID " + id, Toast.LENGTH_SHORT).show();
            clearInputs();
            loadRecords();
        } else {
            Toast.makeText(this, "No record found with ID " + id, Toast.LENGTH_SHORT).show();
        }
    }

    private void loadRecords() {
        List<DatabaseHelper.Student> students = dbHelper.getAllStudents();
        adapter.setStudents(students);
        tvCount.setText("Saved Records (" + students.size() + ") - Tap an item to select");
    }

    private Integer parseId() {
        String idText = etId.getText().toString().trim();
        if (TextUtils.isEmpty(idText)) {
            Toast.makeText(this, "Enter or tap a record ID first", Toast.LENGTH_SHORT).show();
            return null;
        }
        try {
            return Integer.parseInt(idText);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "ID must be a number", Toast.LENGTH_SHORT).show();
            return null;
        }
    }

    private void clearInputs() {
        etId.setText("");
        etName.setText("");
        etEmail.setText("");
    }
}
