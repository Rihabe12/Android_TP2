package com.example.mynotes.adapter;

import android.content.Context;
import android.graphics.Color;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.example.mynotes.R;
import com.example.mynotes.model.Note;

import java.util.ArrayList;

/**
 * Adaptateur personnalisé pour afficher les notes dans une ListView
 */
public class NoteAdapter extends ArrayAdapter<Note> {

    private static final String TAG = "NoteAdapter";
    private Context context;
    private ArrayList<Note> notes;

    public NoteAdapter(Context context, ArrayList<Note> notes) {
        super(context, R.layout.item_note, notes);
        this.context = context;
        this.notes = notes;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        try {
            // Récupérer la note à cette position
            Note note = notes.get(position);

            Log.d(TAG, "Affichage note position " + position + ": " + note.getNom());

            // Réutiliser ou créer une nouvelle vue
            if (convertView == null) {
                LayoutInflater inflater = LayoutInflater.from(context);
                convertView = inflater.inflate(R.layout.item_note, parent, false);
            }

            // Récupérer les vues du layout item_note
            TextView txtItemNom = convertView.findViewById(R.id.txtNom);
            TextView txtItemDesc = convertView.findViewById(R.id.txtDesc);
            TextView txtItemDate = convertView.findViewById(R.id.txtDate);
            TextView txtItemPriorite = convertView.findViewById(R.id.txtPriorite);

            // Remplir les données
            if (txtItemNom != null) {
                txtItemNom.setText(note.getNom());
            }

            if (txtItemDesc != null) {
                // Limiter la description à 50 caractères
                String desc = note.getDesc();
                if (desc != null && desc.length() > 50) {
                    desc = desc.substring(0, 47) + "...";
                }
                txtItemDesc.setText(desc);
            }

            if (txtItemDate != null) {
                txtItemDate.setText(note.getDate());
            }

            // Gérer la priorité avec badge coloré
            if (txtItemPriorite != null) {
                String priorite = note.getPriorite().toLowerCase().trim();

                switch (priorite) {
                    case "haute":
                    case "high":
                        txtItemPriorite.setText("Haute");
                        txtItemPriorite.setBackgroundResource(R.drawable.bg_priority_high);
                        txtItemPriorite.setTextColor(Color.parseColor("#EF4444"));
                        break;

                    case "moyenne":
                    case "medium":
                        txtItemPriorite.setText("Moyenne");
                        txtItemPriorite.setBackgroundResource(R.drawable.bg_priority_medium);
                        txtItemPriorite.setTextColor(Color.parseColor("#F59E0B"));
                        break;

                    case "basse":
                    case "low":
                        txtItemPriorite.setText("Basse");
                        txtItemPriorite.setBackgroundResource(R.drawable.bg_priority_low);
                        txtItemPriorite.setTextColor(Color.parseColor("#10B981"));
                        break;

                    default:
                        txtItemPriorite.setText(note.getPriorite());
                        txtItemPriorite.setBackgroundResource(R.drawable.bg_priority_medium);
                        txtItemPriorite.setTextColor(Color.parseColor("#F59E0B"));
                        break;
                }
            }

            return convertView;

        } catch (Exception e) {
            Log.e(TAG, "❌ Erreur dans getView: " + e.getMessage());
            e.printStackTrace();
            return convertView;
        }
    }
}