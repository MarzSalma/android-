package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    double euroToDinar = 3.4;
    double dinarToEuro = 1 / 3.4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.ex2);


        EditText montant = findViewById(R.id.inputAmount);
        RadioButton dinarToEuroBtn = findViewById(R.id.dinarToEuro);
        RadioButton euroToDinarBtn = findViewById(R.id.euroToDinar);
        Button convertir = findViewById(R.id.btn_convert);
        Button annuler = findViewById(R.id.btn_cancel);
        TextView resultat = findViewById(R.id.result);


        convertir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String texte = montant.getText().toString();

                if (texte.isEmpty()) {
                    resultat.setText("Veuillez entrer un montant !");
                    return;
                }

                double valeur = Double.parseDouble(texte);
                double res;

                if (dinarToEuroBtn.isChecked()) {
                    res = valeur * dinarToEuro;
                    resultat.setText(valeur + " Dinar = " + String.format("%.2f", res) + " Euro");
                } else if (euroToDinarBtn.isChecked()) {
                    res = valeur * euroToDinar;
                    resultat.setText(valeur + " Euro = " + String.format("%.2f", res) + " Dinar");
                } else {
                    resultat.setText("Choisissez une conversion !");
                }
            }
        });

        annuler.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                montant.setText("");
                resultat.setText("Le résultat s'affichera ici");
                dinarToEuroBtn.setChecked(true);
            }
        });
    }
}
