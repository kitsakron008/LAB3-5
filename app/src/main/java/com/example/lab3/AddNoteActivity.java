package com.example.lab3;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

public class AddNoteActivity extends AppCompatActivity {

    EditText editUsername, editStudentId, editEmail;
    EditText editTitle, editContent;
    TextView showNote;
    Button createTextNoteBtn, createChecklistNoteBtn, backToMainBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_note);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize UI components
        editUsername = findViewById(R.id.editUsername);
        editStudentId = findViewById(R.id.editStudentId);
        editEmail = findViewById(R.id.editEmail);
        editTitle = findViewById(R.id.editTitle);
        editContent = findViewById(R.id.editContent);
        showNote = findViewById(R.id.showNoteTextView);
        createTextNoteBtn = findViewById(R.id.createTextNoteBtn);
        createChecklistNoteBtn = findViewById(R.id.createChecklistNoteBtn);
        backToMainBtn = findViewById(R.id.backToMainBtn);

        // Event Listener for creating Text Note
        createTextNoteBtn.setOnClickListener(v -> {
            String username = editUsername.getText().toString();
            String studentId = editStudentId.getText().toString();
            String email = editEmail.getText().toString();
            if (username.isEmpty() || studentId.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, "Please fill in all user info", Toast.LENGTH_SHORT).show();
                return;
            }
            User user = new User(username, studentId, email);

            String title = editTitle.getText().toString();
            String content = editContent.getText().toString();
            String createdDate = new Date().toString();
            if (title.isEmpty() || content.isEmpty()) {
                Toast.makeText(this, "Please fill in note title and content", Toast.LENGTH_SHORT).show();
                return;
            }
            TextNote textNote = new TextNote(title, createdDate, user);
            textNote.setTextContent(content);
            showNote.setText(textNote.display());
        });

        // Event Listener for creating Checklist Note
        createChecklistNoteBtn.setOnClickListener(v -> {
            String username = editUsername.getText().toString();
            String studentId = editStudentId.getText().toString();
            String email = editEmail.getText().toString();
            if (username.isEmpty() || studentId.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, "Please fill in all user info", Toast.LENGTH_SHORT).show();
                return;
            }
            User user = new User(username, studentId, email);

            String title = editTitle.getText().toString();
            String content = editContent.getText().toString();
            String createdDate = new Date().toString();
            if (title.isEmpty() || content.isEmpty()) {
                Toast.makeText(this, "Please fill in note title and checklist items", Toast.LENGTH_SHORT).show();
                return;
            }
            List<String> items = Arrays.asList(content.split(","));
            CheckListNote checkListNote = new CheckListNote(title, createdDate, items, user);
            showNote.setText(checkListNote.display());
        });

        // Event Listener for Back button
        backToMainBtn.setOnClickListener(v -> finish());
    }
}