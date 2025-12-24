package com.example.mynotes.activities;

import android.Manifest;
import android.content.ContentValues;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.example.mynotes.R;
import com.example.mynotes.model.Note;

import java.io.OutputStream;

public class DetailsNoteActivity extends AppCompatActivity {

    private static final String TAG = "DetailsNoteActivity";
    private static final int PERMISSION_REQUEST_CODE = 100;

    private TextView txtNom, txtDesc, txtDate, txtPriorite;
    private Button btnRetour, btnCapture;
    private ScrollView scrollView;
    private Note currentNote;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Log.d(TAG, "════════════════════════════════════════");
        Log.d(TAG, "onCreate - Activity démarrée");
        Log.d(TAG, "════════════════════════════════════════");

        setContentView(R.layout.activity_details_note);

        // Initialisation des vues
        try {
            scrollView = findViewById(R.id.scrollView); // Ajoute l'ID au ScrollView dans le XML
            txtNom = findViewById(R.id.txtNom);
            txtDesc = findViewById(R.id.txtDesc);
            txtDate = findViewById(R.id.txtDate);
            txtPriorite = findViewById(R.id.txtPriorite);
            btnRetour = findViewById(R.id.btnRetour);
            btnCapture = findViewById(R.id.btnCapture);

            Log.d(TAG, "✅ Toutes les vues initialisées avec succès");

        } catch (Exception e) {
            Log.e(TAG, "❌ ERREUR lors de l'initialisation des vues: " + e.getMessage());
            e.printStackTrace();
            Toast.makeText(this, "Erreur d'initialisation", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        // Récupération de la note passée en intent
        try {
            Log.d(TAG, "Tentative de récupération de la note depuis l'Intent...");

            currentNote = (Note) getIntent().getSerializableExtra("note");

            if (currentNote != null) {
                Log.d(TAG, "✅ Note récupérée avec succès!");
                Log.d(TAG, "Détails de la note:");
                Log.d(TAG, "  - Nom: " + currentNote.getNom());
                Log.d(TAG, "  - Description: " + currentNote.getDesc());
                Log.d(TAG, "  - Date: " + currentNote.getDate());
                Log.d(TAG, "  - Priorité: " + currentNote.getPriorite());

                displayNote(currentNote);

            } else {
                Log.e(TAG, "❌ ERREUR: La note est NULL!");
                Toast.makeText(this, "Erreur: Aucune note à afficher", Toast.LENGTH_LONG).show();
                finish();
            }

        } catch (ClassCastException e) {
            Log.e(TAG, "❌ ERREUR de cast: L'objet n'est pas une Note");
            e.printStackTrace();
            Toast.makeText(this, "Erreur: Type d'objet invalide", Toast.LENGTH_LONG).show();
            finish();

        } catch (Exception e) {
            Log.e(TAG, "❌ ERREUR inattendue: " + e.getMessage());
            e.printStackTrace();
            Toast.makeText(this, "Erreur inattendue", Toast.LENGTH_LONG).show();
            finish();
        }

        // Configuration du bouton retour
        if (btnRetour != null) {
            btnRetour.setOnClickListener(v -> {
                Log.d(TAG, "Bouton retour cliqué");
                finish();
            });
        }

        // Configuration du bouton capture
        if (btnCapture != null) {
            btnCapture.setOnClickListener(v -> {
                Log.d(TAG, "🔵 Bouton capture cliqué");

                // Vérifier les permissions
                if (checkPermission()) {
                    captureScreen();
                } else {
                    requestPermission();
                }
            });
        }
    }

    /**
     * Affiche les détails de la note dans l'interface
     */
    private void displayNote(Note note) {
        try {
            Log.d(TAG, "════════════════════════════════════════");
            Log.d(TAG, "Affichage de la note");
            Log.d(TAG, "════════════════════════════════════════");

            // Afficher le nom
            if (txtNom != null && note.getNom() != null) {
                txtNom.setText(note.getNom());
                Log.d(TAG, "✅ Nom affiché: " + note.getNom());
            }

            // Afficher la description
            if (txtDesc != null && note.getDesc() != null) {
                txtDesc.setText(note.getDesc());
                Log.d(TAG, "✅ Description affichée: " + note.getDesc());
            }

            // Afficher la date
            if (txtDate != null && note.getDate() != null) {
                txtDate.setText(note.getDate());
                Log.d(TAG, "✅ Date affichée: " + note.getDate());
            }

            // Gérer la priorité avec badge coloré
            if (txtPriorite != null && note.getPriorite() != null) {
                String priorite = note.getPriorite().toLowerCase().trim();
                Log.d(TAG, "Traitement de la priorité: '" + priorite + "'");

                switch (priorite) {
                    case "haute":
                    case "high":
                        txtPriorite.setText("Haute");
                        txtPriorite.setBackgroundResource(R.drawable.bg_priority_high);
                        txtPriorite.setTextColor(Color.parseColor("#EF4444"));
                        Log.d(TAG, "✅ Badge priorité: Haute (rouge)");
                        break;

                    case "moyenne":
                    case "medium":
                        txtPriorite.setText("Moyenne");
                        txtPriorite.setBackgroundResource(R.drawable.bg_priority_medium);
                        txtPriorite.setTextColor(Color.parseColor("#F59E0B"));
                        Log.d(TAG, "✅ Badge priorité: Moyenne (orange)");
                        break;

                    case "basse":
                    case "low":
                        txtPriorite.setText("Basse");
                        txtPriorite.setBackgroundResource(R.drawable.bg_priority_low);
                        txtPriorite.setTextColor(Color.parseColor("#10B981"));
                        Log.d(TAG, "✅ Badge priorité: Basse (vert)");
                        break;

                    default:
                        txtPriorite.setText(note.getPriorite());
                        txtPriorite.setBackgroundResource(R.drawable.bg_priority_medium);
                        txtPriorite.setTextColor(Color.parseColor("#F59E0B"));
                        Log.d(TAG, "⚠️ Badge priorité: Par défaut");
                        break;
                }
            }

            Toast.makeText(this, "Note chargée avec succès", Toast.LENGTH_SHORT).show();
            Log.d(TAG, "✅ Affichage terminé avec succès");

        } catch (Exception e) {
            Log.e(TAG, "❌ ERREUR dans displayNote: " + e.getMessage());
            e.printStackTrace();
            Toast.makeText(this, "Erreur d'affichage: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    /**
     * Capture l'écran de l'activité actuelle
     */
    private void captureScreen() {
        try {
            Log.d(TAG, "════════════════════════════════════════");
            Log.d(TAG, "📸 Début de la capture d'écran");
            Log.d(TAG, "════════════════════════════════════════");

            // Obtenir la vue racine (tout l'écran)
            View rootView = getWindow().getDecorView().getRootView();

            // Créer un bitmap de la taille de la vue
            Bitmap bitmap = Bitmap.createBitmap(
                    rootView.getWidth(),
                    rootView.getHeight(),
                    Bitmap.Config.ARGB_8888
            );

            // Dessiner la vue sur le bitmap
            Canvas canvas = new Canvas(bitmap);
            rootView.draw(canvas);

            Log.d(TAG, "✅ Bitmap créé avec succès");
            Log.d(TAG, "Dimensions: " + bitmap.getWidth() + "x" + bitmap.getHeight());

            // Sauvegarder dans la galerie
            String fileName = "Note_" + currentNote.getNom().replaceAll("[^a-zA-Z0-9]", "_")
                    + "_" + System.currentTimeMillis() + ".jpg";

            boolean saved = saveToGallery(bitmap, fileName);

            if (saved) {
                Log.d(TAG, "✅ Capture sauvegardée: " + fileName);
                Toast.makeText(this,
                        "✅ Capture enregistrée dans la galerie",
                        Toast.LENGTH_LONG).show();
            } else {
                Log.e(TAG, "❌ Échec de la sauvegarde");
                Toast.makeText(this,
                        "❌ Erreur lors de l'enregistrement",
                        Toast.LENGTH_LONG).show();
            }

        } catch (Exception e) {
            Log.e(TAG, "❌ ERREUR lors de la capture: " + e.getMessage());
            e.printStackTrace();
            Toast.makeText(this,
                    "Erreur: " + e.getMessage(),
                    Toast.LENGTH_LONG).show();
        }
    }

    /**
     * Sauvegarde le bitmap dans la galerie
     */
    private boolean saveToGallery(Bitmap bitmap, String fileName) {
        try {
            OutputStream fos;

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                // Pour Android 10 et supérieur (API 29+)
                ContentValues values = new ContentValues();
                values.put(MediaStore.Images.Media.DISPLAY_NAME, fileName);
                values.put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg");
                values.put(MediaStore.Images.Media.RELATIVE_PATH,
                        Environment.DIRECTORY_PICTURES + "/MyNotes");

                Uri uri = getContentResolver().insert(
                        MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
                        values
                );

                if (uri == null) {
                    Log.e(TAG, "❌ URI est null");
                    return false;
                }

                fos = getContentResolver().openOutputStream(uri);

            } else {
                // Pour Android 9 et inférieur
                String imagesDir = Environment.getExternalStoragePublicDirectory(
                        Environment.DIRECTORY_PICTURES
                ).toString() + "/MyNotes";

                java.io.File dir = new java.io.File(imagesDir);
                if (!dir.exists()) {
                    dir.mkdirs();
                }

                java.io.File imageFile = new java.io.File(dir, fileName);
                fos = new java.io.FileOutputStream(imageFile);
            }

            // Compresser et sauvegarder
            bitmap.compress(Bitmap.CompressFormat.JPEG, 95, fos);

            if (fos != null) {
                fos.flush();
                fos.close();
            }

            Log.d(TAG, "✅ Image sauvegardée avec succès");
            return true;

        } catch (Exception e) {
            Log.e(TAG, "❌ Erreur dans saveToGallery: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Vérifie si les permissions de stockage sont accordées
     */
    private boolean checkPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            // Android 10+ n'a pas besoin de permission pour MediaStore
            return true;
        }

        int result = ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.WRITE_EXTERNAL_STORAGE
        );
        return result == PackageManager.PERMISSION_GRANTED;
    }

    /**
     * Demande les permissions de stockage
     */
    private void requestPermission() {
        ActivityCompat.requestPermissions(
                this,
                new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE},
                PERMISSION_REQUEST_CODE
        );
    }

    /**
     * Gère la réponse de la demande de permission
     */
    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == PERMISSION_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Log.d(TAG, "✅ Permission accordée");
                captureScreen();
            } else {
                Log.e(TAG, "❌ Permission refusée");
                Toast.makeText(this,
                        "Permission refusée. Impossible de sauvegarder la capture.",
                        Toast.LENGTH_LONG).show();
            }
        }
    }
}