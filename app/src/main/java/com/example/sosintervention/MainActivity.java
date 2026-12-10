package com.example.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

// el activity el loula : el annuaire mta3 les experts
public class MainActivity extends AppCompatActivity {
    CheckBox cbDispo;
    ListView lv;
    ExpertAdapter adapter;

    // liste kamla (ma tetbaddelch abadan) w liste affichée (hiya eli fel adapter)
    ArrayList<Expert> tousLesExperts = new ArrayList<Expert>();
    ArrayList<Expert> listeAffichee = new ArrayList<Expert>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // nlinkiw el CheckBox w el ListView mel XML
        cbDispo = (CheckBox) findViewById(R.id.cb_dispo_ab);
        lv = (ListView) findViewById(R.id.lv_experts_ab);

        // n3abbiw el liste el kamla w ncopiwha fel liste affichée
        chargerExperts();
        for (int i = 0; i < tousLesExperts.size(); i++)
            listeAffichee.add(tousLesExperts.get(i));

        // el adapter yetkawen mara barka (ma n3awedch new ExpertAdapter)
        adapter = new ExpertAdapter(this, listeAffichee);
        lv.setAdapter(adapter);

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

    // android:onClick mta3 el CheckBox : na3mlou refresh lel adapter el mawjoud
    public void filtrer(View v) {
        // nfarghou el liste affichée bech n3awdou n3abbiwha selon el filtre
        listeAffichee.clear();
        for (int i = 0; i < tousLesExperts.size(); i++) {
            Expert e = tousLesExperts.get(i);
            // ken el CheckBox mouch cochée n7ottou el kol, sinon ken eli disponible
            if (!cbDispo.isChecked() || e.isEstDisponible())
                listeAffichee.add(e);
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