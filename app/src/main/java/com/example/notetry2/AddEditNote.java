package com.example.notetry2;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class AddEditNote extends AppCompatActivity {

    private EditText titleEditText, contentEditText;
    private Button saveButton;
    private DB_Helper db;
    private int noteId = -1;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.add_edit_note);

        titleEditText = findViewById(R.id.editTitle);
        contentEditText = findViewById(R.id.editContent);
        saveButton = findViewById(R.id.saveButton);

        db = new DB_Helper(this);
        if (getIntent() != null && getIntent().hasExtra("noteId")) {

            int noteId = getIntent().getIntExtra("noteId", -1);

            if (noteId != -1) {
                Note note = db.getNoteById(noteId);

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
           // Toast.makeText(this, "Note added", Toast.LENGTH_SHORT).show();
        } else {
            note.setId(noteId);
            db.updateNote(note);
           // Toast.makeText(this, "Note updated", Toast.LENGTH_SHORT).show(
        }

        finish();
    }
}
