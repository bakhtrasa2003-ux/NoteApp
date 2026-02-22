package com.example.notetry2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;


public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private SearchView searchView;
    private NoteAppAdapter adapter;
    private DB_Helper db;
    private List<Note> noteList;
    private List<Note> filteredList;



    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        searchView = findViewById(R.id.searchView);
        recyclerView = findViewById(R.id.recycler_notes);
        FloatingActionButton fab = findViewById(R.id.add_note);

        db = new DB_Helper(this);
        noteList = db.getAllNotes();
        filteredList = new ArrayList<>(noteList);

        adapter = new NoteAppAdapter(this, filteredList, note -> {
            Intent intent = new Intent(MainActivity.this, AddEditNote.class);
            intent.putExtra("noteId", note.getId());
            startActivity(intent);
        });

        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        recyclerView.setAdapter(adapter);


        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filterNotes(newText);
                return true;
            }
        });


        fab.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, AddEditNote.class)));
    }

    private void filterNotes(String text) {
        filteredList.clear();

        if (text.isEmpty()) {
            filteredList.addAll(noteList);
        } else {
            for (Note note : noteList) {
                if (note.getTitle().toLowerCase().contains(text.toLowerCase()) ||
                        note.getContent().toLowerCase().contains(text.toLowerCase())) {
                    filteredList.add(note);
                }
            }
        }

        adapter.notifyDataSetChanged();
    }

    @Override
    protected void onResume() {
        super.onResume();

        noteList.clear();
        noteList.addAll(db.getAllNotes());

        filterNotes("");
    }
}

