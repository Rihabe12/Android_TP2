package com.example.mynotes.activities;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import com.example.mynotes.R;
import com.example.mynotes.adapter.NoteAdapter;
import com.example.mynotes.model.Note;

import java.util.ArrayList;

public class NoteListActivity extends AppCompatActivity {

    private static final String TAG = "NoteListActivity";

    ArrayList<Note> notes;
    NoteAdapter adapter;
    ListView listView;
    FloatingActionButton btnAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_note_list);

        Log.d(TAG, "════════════════════════════════════════");
        Log.d(TAG, "NoteListActivity - onCreate");
        Log.d(TAG, "════════════════════════════════════════");

        // Initialisation de la ListView
        listView = findViewById(R.id.listViewNotes);
        btnAdd = findViewById(R.id.btnAdd);

        if (listView == null) {
            Log.e(TAG, "❌ ERREUR: ListView est NULL!");
            return;
        }

        if (btnAdd == null) {
            Log.e(TAG, "❌ ERREUR: FloatingActionButton est NULL!");
            return;
        }

        Log.d(TAG, "✅ ListView et FloatingActionButton initialisés");

        // Initialisation de la liste de notes
        notes = new ArrayList<>();
        adapter = new NoteAdapter(this, notes);
        listView.setAdapter(adapter);

        Log.d(TAG, "✅ Adapter configuré avec " + notes.size() + " notes");

        // Bouton pour ajouter une note
        btnAdd.setOnClickListener(v -> {
            Log.d(TAG, "🔵 Clic sur le bouton Ajouter");
            Intent intent = new Intent(this, AddNoteActivity.class);
            startActivityForResult(intent, 1);
        });

        // IMPORTANT: Listener pour le clic sur une note
        listView.setOnItemClickListener((parent, view, position, id) -> {
            Log.d(TAG, "════════════════════════════════════════");
            Log.d(TAG, "🔵 CLIC DÉTECTÉ sur la note à la position: " + position);
            Log.d(TAG, "════════════════════════════════════════");

            try {
                // Récupérer la note cliquée
                Note clickedNote = notes.get(position);

                Log.d(TAG, "Note sélectionnée:");
                Log.d(TAG, "  - Nom: " + clickedNote.getNom());
                Log.d(TAG, "  - Description: " + clickedNote.getDesc());
                Log.d(TAG, "  - Date: " + clickedNote.getDate());
                Log.d(TAG, "  - Priorité: " + clickedNote.getPriorite());

                // Vérifier que la note n'est pas null
                if (clickedNote == null) {
                    Log.e(TAG, "❌ ERREUR: La note à la position " + position + " est NULL!");
                    Toast.makeText(this, "Erreur: Note invalide", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Créer l'intent pour DetailsNoteActivity
                Log.d(TAG, "Création de l'Intent pour DetailsNoteActivity...");
                Intent intent = new Intent(NoteListActivity.this, DetailsNoteActivity.class);

                // Passer la note en extra
                intent.putExtra("note", clickedNote);
                Log.d(TAG, "✅ Note ajoutée à l'Intent");

                // Démarrer l'activité
                Log.d(TAG, "🚀 Démarrage de DetailsNoteActivity...");
                startActivity(intent);

                Log.d(TAG, "✅ startActivity() appelé avec succès");
                Log.d(TAG, "════════════════════════════════════════");

            } catch (Exception e) {
                Log.e(TAG, "════════════════════════════════════════");
                Log.e(TAG, "❌ ERREUR lors du clic sur la note!");
                Log.e(TAG, "════════════════════════════════════════");
                Log.e(TAG, "Message: " + e.getMessage());
                e.printStackTrace();
                Toast.makeText(this, "Erreur: " + e.getMessage(), Toast.LENGTH_LONG).show();
            }
        });

        Log.d(TAG, "✅ ItemClickListener configuré");
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        Log.d(TAG, "════════════════════════════════════════");
        Log.d(TAG, "onActivityResult appelé");
        Log.d(TAG, "  - requestCode: " + requestCode);
        Log.d(TAG, "  - resultCode: " + resultCode);
        Log.d(TAG, "════════════════════════════════════════");

        if (requestCode == 1 && resultCode == RESULT_OK) {
            try {
                Note note = (Note) data.getSerializableExtra("note");

                if (note != null) {
                    Log.d(TAG, "✅ Nouvelle note reçue:");
                    Log.d(TAG, "  - Nom: " + note.getNom());
                    Log.d(TAG, "  - Description: " + note.getDesc());
                    Log.d(TAG, "  - Date: " + note.getDate());
                    Log.d(TAG, "  - Priorité: " + note.getPriorite());

                    notes.add(note);
                    adapter.notifyDataSetChanged();

                    Log.d(TAG, "✅ Note ajoutée à la liste. Total: " + notes.size() + " notes");
                    Toast.makeText(this, "Note ajoutée: " + note.getNom(), Toast.LENGTH_SHORT).show();
                } else {
                    Log.e(TAG, "❌ ERREUR: Note reçue est NULL!");
                }

            } catch (Exception e) {
                Log.e(TAG, "❌ ERREUR dans onActivityResult: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume - Activité visible. Nombre de notes: " + notes.size());
    }
}