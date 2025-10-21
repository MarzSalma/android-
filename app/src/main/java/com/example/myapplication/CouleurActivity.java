package com.example.myapplication;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CouleurActivity extends AppCompatActivity {

    TextView zone;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.ex3);

        zone = findViewById(R.id.zoneColore);
    }

    public void rouge(View v) {
        zone.setBackgroundColor(getResources().getColor(R.color.Rouge));
        Toast.makeText(this, "Couleur choisie : Rouge", Toast.LENGTH_SHORT).show();
    }

    public void jaune(View v) {
        zone.setBackgroundColor(getResources().getColor(R.color.Jaune));
        Toast.makeText(this, "Couleur choisie : Jaune", Toast.LENGTH_SHORT).show();
    }

    public void vert(View v) {
        zone.setBackgroundColor(getResources().getColor(R.color.Vert));
        Toast.makeText(this, "Couleur choisie : Vert", Toast.LENGTH_SHORT).show();
    }

    public void bleu(View v) {
        zone.setBackgroundColor(getResources().getColor(R.color.Bleu));
        Toast.makeText(this, "Couleur choisie : Bleu", Toast.LENGTH_SHORT).show();
    }
}
