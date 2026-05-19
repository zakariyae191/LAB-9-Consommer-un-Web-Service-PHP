package com.example.projetws;

import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.projetws.beans.Etudiant;
import com.google.gson.Gson;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ListEtudiantActivity extends AppCompatActivity {
    private static final String TAG = "LISTE_ETUDIANTS";

    private Button btnRefresh;
    private ListView listEtudiants;
    private RequestQueue requestQueue;
    private ArrayAdapter<Etudiant> adapter;
    private final List<Etudiant> etudiants = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_etudiant);

        btnRefresh = findViewById(R.id.btnRefresh);
        listEtudiants = findViewById(R.id.listEtudiants);

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                etudiants
        );
        listEtudiants.setAdapter(adapter);

        requestQueue = Volley.newRequestQueue(this);
        btnRefresh.setOnClickListener(v -> chargerEtudiants());

        chargerEtudiants();
    }

    private void chargerEtudiants() {
        StringRequest request = new StringRequest(
                Request.Method.GET,
                ApiConfig.LOAD_ETUDIANT_URL,
                response -> {
                    try {
                        Log.d(TAG, response);
                        Etudiant[] result = new Gson().fromJson(response, Etudiant[].class);
                        etudiants.clear();
                        if (result != null) {
                            etudiants.addAll(Arrays.asList(result));
                        }
                        adapter.notifyDataSetChanged();
                        Toast.makeText(this, "Liste actualisee", Toast.LENGTH_SHORT).show();
                    } catch (Exception e) {
                        Log.e(TAG, "Erreur parsing JSON : " + response, e);
                        Toast.makeText(this, "Format JSON invalide", Toast.LENGTH_LONG).show();
                    }
                },
                error -> {
                    Log.e(TAG, "Erreur Volley : " + error.toString(), error);
                    Toast.makeText(this, "Impossible de charger les etudiants", Toast.LENGTH_LONG).show();
                }
        );

        requestQueue.add(request);
    }
}
