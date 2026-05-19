package com.example.projetws;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private Button btnOpenAdd;
    private Button btnOpenList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnOpenAdd = findViewById(R.id.btnOpenAdd);
        btnOpenList = findViewById(R.id.btnOpenList);

        btnOpenAdd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddEtudiant.class);
            startActivity(intent);
        });

        btnOpenList.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ListEtudiantActivity.class);
            startActivity(intent);
        });
    }
}
