package com.example.notetry2;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class NoteDetail extends AppCompatActivity {

    private EditText titleEditText, contentEditText;
    private Button saveButton;
    private DB_Helper db;
    private int noteId = -1;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_note_detail);

        titleEditText = findViewById(R.id.edtTitle);
        contentEditText = findViewById(R.id.edtContent);
        saveButton = findViewById(R.id.btnSave);

        db = new DB_Helper(this);

        if (getIntent() != null && getIntent().hasExtra("noteId")) {
            noteId = getIntent().getIntExtra("noteId", -1);
            if (noteId != -1) {
                Note note = db.getAllNotes().stream().filter(n -> n.getId() == noteId).findFirst().orElse(null);
                if (note != null) {
                    titleEditText.setText(note.getTitle());
                    contentEditText.setText(note.getContent());
                }
            }
        }

        saveButton.setOnClickListener(v -> saveNote());
    }

    private void saveNote() {
        String title = titleEditText.getText().toString();
        String content = contentEditText.getText().toString();

        if (TextUtils.isEmpty(title)) {
            titleEditText.setError("Title required");
            return;
        }

        Note note = new Note();
        note.setTitle(title);
        note.setContent(content);

        if (noteId == -1) {
            db.addNote(note);
            //Toast.makeText(this, "Note added", Toast.LENGTH_SHORT).show();
        } else {
            note.setId(noteId);
            db.updateNote(note);
           // Toast.makeText(this, "Note updated", Toast.LENGTH_SHORT).show();
        }

        finish();
    }
}