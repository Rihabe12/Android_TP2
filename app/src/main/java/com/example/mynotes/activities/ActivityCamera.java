package com.example.mynotes.activities;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mynotes.R;

public class ActivityCamera extends AppCompatActivity {

    private ImageView imgPreview;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_camera);

        Button btnCapture = findViewById(R.id.btnCapture);
        imgPreview = findViewById(R.id.imgPreview);

        btnCapture.setText("Capture écran");

        btnCapture.setOnClickListener(v -> takeScreenshot());
    }

    private void takeScreenshot() {
        // Capturer la vue entière de l'activité
        View rootView = getWindow().getDecorView().getRootView();
        rootView.setDrawingCacheEnabled(true);
        Bitmap bitmap = Bitmap.createBitmap(rootView.getDrawingCache());
        rootView.setDrawingCacheEnabled(false);

        // Afficher dans ImageView
        imgPreview.setImageBitmap(bitmap);

        // Sauvegarder dans la galerie
        String savedURL = MediaStore.Images.Media.insertImage(
                getContentResolver(),
                bitmap,
                "capture_" + System.currentTimeMillis(),
                "Capture d'écran depuis NotesApp"
        );

        if (savedURL != null) {
            Toast.makeText(this, "Capture enregistrée dans la galerie", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Erreur lors de l'enregistrement", Toast.LENGTH_SHORT).show();
        }
    }
}