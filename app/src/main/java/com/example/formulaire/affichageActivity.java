package com.example.formulaire;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class affichageActivity extends AppCompatActivity {

    private TextView Recap_all;
    private Button boutonRetour;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_affichage);

        Recap_all = findViewById(R.id.Recap_all);
        boutonRetour = findViewById(R.id.boutonRetour);

        Intent message = getIntent();

        String nomcomplet     = message.getStringExtra("nom complet");
        String adresse_email   = message.getStringExtra("adresse email");
        String Numero_telephone   = message.getStringExtra("Numero de telephone");
        String adresse_domicile = message.getStringExtra("adresse de domicile");
        String ville_domicile   = message.getStringExtra("ville de domicile");

        String resume = "Nom : " + safe(nomcomplet) +
                "\nEmail : " + safe(adresse_email) +
                "\nPhone : " + safe(Numero_telephone) +
                "\nAdresse : " + safe(adresse_domicile) +
                "\nVille : " + safe(ville_domicile);

        Recap_all.setText(resume);

        boutonRetour.setOnClickListener(v -> finish());
    }
    private String safe(String x) {
        return (x == null || x.trim().isEmpty()) ? "—" : x.trim();
    }
}
