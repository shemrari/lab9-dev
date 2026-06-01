package com.example.getudiant.adapter;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.example.getudiant.R;
import com.example.getudiant.beans.Etudiant;

import java.util.List;

public class EtudiantAdapter extends BaseAdapter {
    private List<Etudiant> etudiants;
    private LayoutInflater inflater;

    public EtudiantAdapter(Activity activity, List<Etudiant> etudiants) {
        this.etudiants = etudiants;
        this.inflater = (LayoutInflater) activity.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
    }

    @Override
    public int getCount() {
        return etudiants.size();
    }

    @Override
    public Object getItem(int position) {
        return etudiants.get(position);
    }

    @Override
    public long getItemId(int position) {
        return etudiants.get(position).getId();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null)
            convertView = inflater.inflate(R.layout.item_etudiant, null);

        TextView name = convertView.findViewById(R.id.name_item);
        TextView details = convertView.findViewById(R.id.details_item);

        Etudiant e = etudiants.get(position);
        name.setText(e.getNom().toUpperCase() + " " + e.getPrenom());
        details.setText(e.getVille() + " (" + e.getSexe() + ")");

        return convertView;
    }
}