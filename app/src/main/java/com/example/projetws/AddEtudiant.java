package com.example.projetws;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;

import java.util.HashMap;
import java.util.Map;

public class AddEtudiant extends AppCompatActivity implements View.OnClickListener {
    private static final String TAG = "REPONSE";

    private EditText nom;
    private EditText prenom;
    private Spinner ville;
    private RadioButton m;
    private RadioButton f;
    private RadioGroup radioGroupSexe;
    private Button add;
    private RequestQueue requestQueue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_etudiant);

        nom = findViewById(R.id.editNom);
        prenom = findViewById(R.id.editPrenom);
        ville = findViewById(R.id.spinnerVille);
        radioGroupSexe = findViewById(R.id.radioGroupSexe);
        m = findViewById(R.id.radioHomme);
        f = findViewById(R.id.radioFemme);
        add = findViewById(R.id.btnAdd);

        String[] villes = {"Marrakech", "Rabat", "Casablanca"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                villes
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        ville.setAdapter(adapter);

        requestQueue = Volley.newRequestQueue(this);
        add.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.btnAdd) {
            envoyerEtudiant();
        }
    }

    private void envoyerEtudiant() {
        String nomValue = nom.getText().toString().trim();
        String prenomValue = prenom.getText().toString().trim();

        if (TextUtils.isEmpty(nomValue)) {
            nom.setError("Le nom est obligatoire");
            nom.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(prenomValue)) {
            prenom.setError("Le prenom est obligatoire");
            prenom.requestFocus();
            return;
        }

        if (radioGroupSexe.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, "Veuillez choisir le sexe", Toast.LENGTH_SHORT).show();
            return;
        }

        StringRequest request = new StringRequest(
                Request.Method.POST,
                ApiConfig.CREATE_ETUDIANT_URL,
                response -> {
                    // Gson verifie et transforme la reponse JSON avant l'affichage Logcat.
                    try {
                        JsonElement jsonElement = JsonParser.parseString(response);
                        String json = new Gson().toJson(jsonElement);
                        Log.d(TAG, json);
                        Toast.makeText(AddEtudiant.this, "Etudiant ajoute avec succes", Toast.LENGTH_SHORT).show();
                        viderFormulaire();
                    } catch (Exception e) {
                        Log.e(TAG, "Reponse non JSON : " + response, e);
                        Toast.makeText(AddEtudiant.this, "Reponse serveur invalide", Toast.LENGTH_LONG).show();
                    }
                },
                error -> {
                    Log.e(TAG, "Erreur Volley : " + error.toString(), error);
                    Toast.makeText(AddEtudiant.this, "Erreur reseau ou serveur", Toast.LENGTH_LONG).show();
                }
        ) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("nom", nom.getText().toString().trim());
                params.put("prenom", prenom.getText().toString().trim());
                params.put("ville", ville.getSelectedItem().toString());
                params.put("sexe", getSexeSelectionne());
                return params;
            }
        };

        requestQueue.add(request);
    }

    private String getSexeSelectionne() {
        if (m.isChecked()) {
            return "homme";
        }

        if (f.isChecked()) {
            return "femme";
        }

        return "";
    }

    private void viderFormulaire() {
        nom.setText("");
        prenom.setText("");
        ville.setSelection(0);
        radioGroupSexe.clearCheck();
        nom.requestFocus();
    }
}
