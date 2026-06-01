package com.example.getudiant;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnAdd = findViewById(R.id.btnAdd);
        Button btnList = findViewById(R.id.btnList);

        btnAdd.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, AddEtudiant.class));
        });

        btnList.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, ListEtudiant.class));
        });
    }
}