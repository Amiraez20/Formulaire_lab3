package com.example.formulaire;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private EditText nomcomplet, emailaddress, phonenumber, homeaddress, homecity;
    private Button bouton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        nomcomplet    = findViewById(R.id.nomcomplet);
        emailaddress   = findViewById(R.id.emailaddress);
        phonenumber   = findViewById(R.id.phonenumber);
        homeaddress = findViewById(R.id.homeaddress);
        homecity   = findViewById(R.id.homecity);
        bouton = findViewById(R.id.bouton);

        bouton.setOnClickListener(v -> {
            String Nom_t     = nomcomplet.getText().toString().trim();
            String Email_t   = emailaddress.getText().toString().trim();
            String Phone_t   = phonenumber.getText().toString().trim();
            String Adresse_t = homeaddress.getText().toString().trim();
            String Ville_t   = homecity.getText().toString().trim();

            if (Nom_t.isEmpty() || Email_t.isEmpty()) {
                Toast.makeText(this, "Vous devez remplir les Champs -Nom Complet- et -Adresse Email-.", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent i = new Intent(MainActivity.this, affichageActivity.class);

            i.putExtra("nom complet", Nom_t);
            i.putExtra("adresse email", Email_t);
            i.putExtra("Numero de telephone", Phone_t);
            i.putExtra("adresse de domicile", Adresse_t);
            i.putExtra("ville de domicile", Ville_t);

            startActivity(i);
        });
    }
}