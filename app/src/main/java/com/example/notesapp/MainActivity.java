package com.example.notesapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.ImageButton;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    EditText searchBar;
    ImageButton addBtn;
    DatabaseHelper db;
    ArrayList<Note> notes;
    NotesAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recycler);
        searchBar = findViewById(R.id.searchBar);
        addBtn = findViewById(R.id.addBtn);

        db = new DatabaseHelper(this);
        notes = new ArrayList<>();

        loadNotes();

        addBtn.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, AddEditNoteActivity.class));
        });

        searchBar.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s,int start,int count,int after){}
            @Override public void onTextChanged(CharSequence s,int start,int before,int count){
                filterNotes(s.toString());
            }
            @Override public void afterTextChanged(Editable s){}
        });
    }

    void loadNotes() {
        notes.clear();
        Cursor c = db.getNotes();
        while (c.moveToNext()) {
            notes.add(new Note(
                    c.getString(0),
                    c.getString(1),
                    c.getString(2),
                    c.getString(3)
            ));
        }

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new NotesAdapter(this, notes);
        recyclerView.setAdapter(adapter);
    }

    void filterNotes(String text) {
        ArrayList<Note> filtered = new ArrayList<>();
        for (Note n : notes) {
            if (n.title.toLowerCase().contains(text.toLowerCase())) {
                filtered.add(n);
            }
        }
        adapter = new NotesAdapter(this, filtered);
        recyclerView.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadNotes();
    }
}
