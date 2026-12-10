package com.example.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.ListView;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

// el activity el loula : el annuaire mta3 les experts
public class MainActivity extends AppCompatActivity {
    CheckBox cbDispo;
    Spinner spSpecialite;
    ListView lv;
    ExpertAdapter adapter;

    // liste kamla (ma tetbaddelch abadan) w liste affichée (hiya eli fel adapter)
    ArrayList<Expert> tousLesExperts = new ArrayList<Expert>();
    ArrayList<Expert> listeAffichee = new ArrayList<Expert>();

    // el specialite eli mokhtara fel Spinner
    String specialiteChoisie = "Toutes les spécialités";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // nlinkiw el CheckBox, el Spinner w el ListView mel XML
        cbDispo = (CheckBox) findViewById(R.id.cb_dispo_ab);
        spSpecialite = (Spinner) findViewById(R.id.sp_specialite_ab);
        lv = (ListView) findViewById(R.id.lv_experts_ab);

        // n3abbiw el liste el kamla w ncopiwha fel liste affichée
        chargerExperts();
        for (int i = 0; i < tousLesExperts.size(); i++)
            listeAffichee.add(tousLesExperts.get(i));

        // el adapter yetkawen mara barka (ma n3awedch new ExpertAdapter)
        adapter = new ExpertAdapter(this, listeAffichee);
        lv.setAdapter(adapter);

        // n3abbiw el Spinner bel specialites el kol
        String[] specialites = {
                "Toutes les spécialités",
                "Réparateur machines à café",
                "Serrurier",
                "Plombier",
                "Technicien télécom",
                "Électricien",
                "Technicien climatisation"
        };
        ArrayAdapter<String> spAdapter = new ArrayAdapter<String>(
                this, android.R.layout.simple_spinner_item, specialites);
        spAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spSpecialite.setAdapter(spAdapter);

        // ki el user ybaddel el specialite fel Spinner, n3aytou lel filtre
        spSpecialite.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                specialiteChoisie = specialites[position];
                appliquerFiltres();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        // ki el user yenzel 3la ligne fel ListView (kima TP3)
        lv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                // njibou el expert eli ne5tarou men el liste affichée
                Expert e = listeAffichee.get(position);

                // Intent explicite (chapitre 3) : nab3thou kol les infos + el position
                // el cles yebdew bel initiales mte3na (Utils.cle)
                Intent i = new Intent(MainActivity.this, DetailActivity.class);
                i.putExtra(Utils.cle("EXPERT_NOM"), e.getNom());
                i.putExtra(Utils.cle("EXPERT_SPECIALITE"), e.getSpecialite());
                i.putExtra(Utils.cle("EXPERT_TARIF"), (float) e.getTarifHoraire());
                i.putExtra(Utils.cle("EXPERT_TELEPHONE"), e.getTelephone());
                i.putExtra(Utils.cle("EXPERT_EMAIL"), e.getEmail());
                i.putExtra(Utils.cle("EXPERT_LATITUDE"), (float) e.getLatitude());
                i.putExtra(Utils.cle("EXPERT_LONGITUDE"), (float) e.getLongitude());
                // disponibilité nab3thouha ke texte
                if (e.isEstDisponible())
                    i.putExtra(Utils.cle("EXPERT_DISPONIBLE"), "Disponible");
                else
                    i.putExtra(Utils.cle("EXPERT_DISPONIBLE"), "Indisponible");
                i.putExtra(Utils.cle("EXPERT_ICONE"), e.getIconeResId());
                // el position fel liste affichée (nzidou 1 3ala jal el numero yebda men 1)
                i.putExtra(Utils.cle("EXPERT_POSITION"), position + 1);
                i.putExtra(Utils.cle("EXPERT_TOTAL"), listeAffichee.size());
                startActivity(i);
            }
        });
    }

    // android:onClick mta3 el CheckBox : n3aytou lel methode mta3 el filtrage
    public void filtrer(View v) {
        appliquerFiltres();
    }

    // nfiltriw 7asb el CheckBox w el Spinner ma3a ba3dhom (sans re-instancier l'adapter)
    private void appliquerFiltres() {
        listeAffichee.clear();
        for (int i = 0; i < tousLesExperts.size(); i++) {
            Expert e = tousLesExperts.get(i);
            boolean okDispo = !cbDispo.isChecked() || e.isEstDisponible();
            boolean okSpec = specialiteChoisie.equals("Toutes les spécialités")
                    || e.getSpecialite().equals(specialiteChoisie);

            if (okDispo && okSpec) {
                listeAffichee.add(e);
            }
        }
        // n9ou lel adapter belli el liste tbaddlet bech y3awed yersem el ListView
        adapter.notifyDataSetChanged();
    }

    // 12 experts fictifs (n3abbiw bihom el liste fel bedya)
    void chargerExperts() {
        tousLesExperts.add(new Expert("Karim Ben Salah", "Réparateur machines à café", 45, "+21620000001", "karim.bensalah@example.com", 36.8065, 10.1815, true, R.drawable.ic_cafe));
        tousLesExperts.add(new Expert("Mohamed Trabelsi", "Serrurier", 60, "+21620000002", "mohamed.trabelsi@example.com", 35.8256, 10.6084, false, R.drawable.ic_serrure));
        tousLesExperts.add(new Expert("Sami Gharbi", "Plombier", 40, "+21620000003", "sami.gharbi@example.com", 34.7406, 10.7603, true, R.drawable.ic_plomberie));
        tousLesExperts.add(new Expert("Hichem Jlassi", "Technicien télécom", 55, "+21620000004", "hichem.jlassi@example.com", 36.4561, 10.7376, false, R.drawable.ic_telecom));
        tousLesExperts.add(new Expert("Walid Mansour", "Électricien", 50, "+21620000005", "walid.mansour@example.com", 33.8815, 10.0982, false, R.drawable.ic_electricite));
        tousLesExperts.add(new Expert("Nabil Chaabane", "Technicien climatisation", 70, "+21620000006", "nabil.chaabane@example.com", 37.2744, 9.8739, true, R.drawable.ic_clim));
        tousLesExperts.add(new Expert("Anis Ferchichi", "Serrurier", 35, "+21620000007", "anis.ferchichi@example.com", 35.7643, 10.8113, false, R.drawable.ic_serrure));
        tousLesExperts.add(new Expert("Fares Hamdi", "Réparateur machines à café", 65, "+21620000008", "fares.hamdi@example.com", 36.8008, 10.0334, false, R.drawable.ic_cafe));
        tousLesExperts.add(new Expert("Slim Bouzid", "Plombier", 48, "+21620000009", "slim.bouzid@example.com", 35.6781, 10.0963, true, R.drawable.ic_plomberie));
        tousLesExperts.add(new Expert("Marouen Khlifi", "Technicien télécom", 30, "+21620000010", "marouen.khlifi@example.com", 36.7256, 9.1817, true, R.drawable.ic_telecom));
        tousLesExperts.add(new Expert("Oussama Dridi", "Électricien", 80, "+21620000011", "oussama.dridi@example.com", 33.5731, 11.0211, false, R.drawable.ic_electricite));
        tousLesExperts.add(new Expert("Houssem Ayari", "Technicien climatisation", 52, "+21620000012", "houssem.ayari@example.com", 36.1740, 8.7049, true, R.drawable.ic_clim));
    }
}