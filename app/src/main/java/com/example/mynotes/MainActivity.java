package com.example.mynotes;

import android.content.Intent;
import android.os.Bundle;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mynotes.R;
import com.example.mynotes.activities.AddNoteActivity;
import com.example.mynotes.activities.DetailsNoteActivity;
import com.example.mynotes.adapter.NoteAdapter;
import com.example.mynotes.model.Note;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ArrayList<Note> notes;
    private NoteAdapter adapter;
    private ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        notes = new ArrayList<>();
        adapter = new NoteAdapter(this, notes);
        listView = findViewById(R.id.listViewNotes);
        listView.setAdapter(adapter);

        Button btnAdd = findViewById(R.id.btnAdd);
        btnAdd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddNoteActivity.class);
            startActivityForResult(intent, 1);
        });

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Note note = notes.get(position);
            Intent intent = new Intent(MainActivity.this, DetailsNoteActivity.class);
            intent.putExtra("note", note);
            startActivity(intent);
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1 && resultCode == RESULT_OK) {
            Note note = (Note) data.getSerializableExtra("note");
            notes.add(note);
            adapter.notifyDataSetChanged();
        }
    }
}