package com.example.notesapp;


import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import java.text.SimpleDateFormat;
import java.util.Date;

public class AddEditNoteActivity extends AppCompatActivity {

    EditText title, content;
    Button saveBtn, editBtn;
    DatabaseHelper db;

    String noteId = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_note);

        title = findViewById(R.id.titleInput);
        content = findViewById(R.id.contentInput);
        saveBtn = findViewById(R.id.saveBtn);
        editBtn = findViewById(R.id.editBtn);
        db = new DatabaseHelper(this);

        // Check if opened existing note
        if (getIntent().hasExtra("id")) {

            noteId = getIntent().getStringExtra("id");
            title.setText(getIntent().getStringExtra("title"));
            content.setText(getIntent().getStringExtra("content"));

            // Read only by default
            title.setEnabled(false);
            content.setEnabled(false);

            // Save disabled until edit
            saveBtn.setEnabled(false);

            editBtn.setOnClickListener(v -> {
                title.setEnabled(true);
                content.setEnabled(true);
                saveBtn.setEnabled(true);
                editBtn.setVisibility(View.GONE);
                Toast.makeText(this, "Edit mode enabled", Toast.LENGTH_SHORT).show();
            });

        } else {
            // New Note Mode
            editBtn.setVisibility(Button.GONE);  // No edit button needed
        }

        saveBtn.setOnClickListener(v -> {
            String t = title.getText().toString();
            String c = content.getText().toString();
            String date = new SimpleDateFormat("dd MMM yyyy • hh:mm a").format(new Date());

            if (noteId == null) {
                db.insertNote(t, c, date);
                Toast.makeText(this, "Note Added", Toast.LENGTH_SHORT).show();
            } else {
                db.updateNote(noteId, t, c, date);
                Toast.makeText(this, "Note Updated", Toast.LENGTH_SHORT).show();
            }

            finish();
        });
    }
}
