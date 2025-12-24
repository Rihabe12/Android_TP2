package com.example.mynotes.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mynotes.R;
import com.example.mynotes.model.Note;

public class AddNoteActivity extends AppCompatActivity {

    private EditText edtNom, edtDesc, edtDate;
    private Spinner spinnerPriorite;
    private Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.item_add_note);

        edtNom = findViewById(R.id.edtNom);
        edtDesc = findViewById(R.id.edtDesc);
        edtDate = findViewById(R.id.edtDate);
        spinnerPriorite = findViewById(R.id.spinnerPriorite); // ⚠️ correction ici

        // Créer un ArrayAdapter avec le layout simple pour dropdown
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.priorite_array, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerPriorite.setAdapter(adapter);

        btnSave = findViewById(R.id.btnSave);
        btnSave.setOnClickListener(v -> {
            String nom = edtNom.getText().toString();
            String desc = edtDesc.getText().toString();
            String date = edtDate.getText().toString();
            String priorite = spinnerPriorite.getSelectedItem().toString();

            Note note = new Note(nom, desc, date, priorite);

            Intent intent = new Intent();
            intent.putExtra("note", note);
            setResult(RESULT_OK, intent);
            finish();
        });
    }
}
