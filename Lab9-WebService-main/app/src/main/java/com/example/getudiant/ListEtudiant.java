package com.example.getudiant;

import android.app.AlertDialog;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.getudiant.adapter.EtudiantAdapter;
import com.example.getudiant.beans.Etudiant;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ListEtudiant extends AppCompatActivity {
    private ListView listView;
    private EtudiantAdapter adapter;
    private List<Etudiant> etudiantList;
    private RequestQueue requestQueue;
    
    private String loadUrl = "http://192.168.1.12/WebService_PHP/ws/loadEtudiant.php";
    private String deleteUrl = "http://192.168.1.12/WebService_PHP/ws/deleteEtudiant.php";
    private String updateUrl = "http://192.168.1.12/WebService_PHP/ws/updateEtudiant.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_etudiant);

        listView = findViewById(R.id.listView);
        etudiantList = new ArrayList<>();
        requestQueue = Volley.newRequestQueue(this);

        loadEtudiants();

        listView.setOnItemClickListener((parent, view, position, id) -> {
            showOptionsDialog(etudiantList.get(position));
        });
    }

    private void loadEtudiants() {
        StringRequest request = new StringRequest(Request.Method.POST, loadUrl,
                response -> {
                    Type type = new TypeToken<Collection<Etudiant>>(){}.getType();
                    Collection<Etudiant> etudiants = new Gson().fromJson(response, type);
                    etudiantList.clear();
                    etudiantList.addAll(etudiants);
                    adapter = new EtudiantAdapter(this, etudiantList);
                    listView.setAdapter(adapter);
                },
                error -> Log.e("VOLLEY", error.toString()));
        requestQueue.add(request);
    }

    private void showOptionsDialog(Etudiant etudiant) {
        String[] options = {"Modifier", "Supprimer"};
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Options pour " + etudiant.getNom());
        builder.setItems(options, (dialog, which) -> {
            if (which == 0) showUpdateDialog(etudiant);
            else showDeleteConfirmation(etudiant);
        });
        builder.show();
    }

    private void showDeleteConfirmation(Etudiant etudiant) {
        new AlertDialog.Builder(this)
                .setTitle("Confirmation")
                .setMessage("Voulez-vous vraiment supprimer cet étudiant ?")
                .setPositiveButton("Oui", (dialog, which) -> deleteEtudiant(etudiant.getId()))
                .setNegativeButton("Non", null)
                .show();
    }

    private void deleteEtudiant(int id) {
        StringRequest request = new StringRequest(Request.Method.POST, deleteUrl,
                response -> {
                    Toast.makeText(this, "Supprimé avec succès", Toast.LENGTH_SHORT).show();
                    loadEtudiants();
                },
                error -> Log.e("VOLLEY", error.toString())) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("id", String.valueOf(id));
                return params;
            }
        };
        requestQueue.add(request);
    }

    private void showUpdateDialog(Etudiant etudiant) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = LayoutInflater.from(this).inflate(R.layout.activity_add_etudiant, null);
        builder.setView(view);

        EditText nom = view.findViewById(R.id.nom);
        EditText prenom = view.findViewById(R.id.prenom);
        Spinner ville = view.findViewById(R.id.ville);
        RadioButton m = view.findViewById(R.id.m);
        RadioButton f = view.findViewById(R.id.f);
        view.findViewById(R.id.add).setVisibility(View.GONE); // Cacher le bouton ajouter original

        nom.setText(etudiant.getNom());
        prenom.setText(etudiant.getPrenom());
        if (etudiant.getSexe().equals("homme")) m.setChecked(true); else f.setChecked(true);

        builder.setPositiveButton("Mettre à jour", (dialog, which) -> {
            String sexe = m.isChecked() ? "homme" : "femme";
            updateEtudiant(etudiant.getId(), nom.getText().toString(), prenom.getText().toString(), ville.getSelectedItem().toString(), sexe);
        });
        builder.setNegativeButton("Annuler", null);
        builder.show();
    }

    private void updateEtudiant(int id, String n, String p, String v, String s) {
        StringRequest request = new StringRequest(Request.Method.POST, updateUrl,
                response -> loadEtudiants(),
                error -> Log.e("VOLLEY", error.toString())) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("id", String.valueOf(id));
                params.put("nom", n);
                params.put("prenom", p);
                params.put("ville", v);
                params.put("sexe", s);
                return params;
            }
        };
        requestQueue.add(request);
    }
}