package com.example.sosintervention;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

// el activity ethenia : el fiche mta3 el expert + les 3 actions rapides
public class DetailActivity extends AppCompatActivity {
    String nom, specialite, telephone, email, latitude, longitude;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // na9rou el extras eli jew men MainActivity (chapitre 3 : getIntent)
        Intent i = getIntent();
        nom = i.getStringExtra(Utils.cle("EXPERT_NOM"));
        specialite = i.getStringExtra(Utils.cle("EXPERT_SPECIALITE"));
        float tarif = i.getFloatExtra(Utils.cle("EXPERT_TARIF"), 0);
        telephone = i.getStringExtra(Utils.cle("EXPERT_TELEPHONE"));
        email = i.getStringExtra(Utils.cle("EXPERT_EMAIL"));
        // latitude w longitude nraddouhom String bech nest3mlouhom fel uri mta3 geo
        latitude = String.valueOf(i.getFloatExtra(Utils.cle("EXPERT_LATITUDE"), 0));
        longitude = String.valueOf(i.getFloatExtra(Utils.cle("EXPERT_LONGITUDE"), 0));
        String dispo = i.getStringExtra(Utils.cle("EXPERT_DISPONIBLE"));
        int icone = i.getIntExtra(Utils.cle("EXPERT_ICONE"), 0);
        int position = i.getIntExtra(Utils.cle("EXPERT_POSITION"), 0);
        int total = i.getIntExtra(Utils.cle("EXPERT_TOTAL"), 0);

        // nlinkiw les composants mel XML
        ImageView img = (ImageView) findViewById(R.id.img_icone_detail_ab);
        TextView tvNom = (TextView) findViewById(R.id.tv_nom_detail_ab);
        TextView tvSpec = (TextView) findViewById(R.id.tv_specialite_detail_ab);
        TextView tvTarif = (TextView) findViewById(R.id.tv_tarif_detail_ab);
        TextView tvDispo = (TextView) findViewById(R.id.tv_dispo_detail_ab);
        TextView tvTel = (TextView) findViewById(R.id.tv_tel_detail_ab);
        TextView tvEmail = (TextView) findViewById(R.id.tv_email_detail_ab);
        TextView tvRang = (TextView) findViewById(R.id.tv_rang_ab);

        // n3abbiw el fiche bel données eli jew
        img.setImageResource(icone);
        tvNom.setText(nom);
        tvSpec.setText(specialite);
        tvTarif.setText(getString(R.string.tarif_format, tarif));
        tvDispo.setText(dispo);
        tvTel.setText(telephone);
        tvEmail.setText(email);
        // el rang : "Intervenant n°4 sur 12"
        tvRang.setText(getString(R.string.rang_format, position, total));
    }

    // bouton Appeler : ACTION_DIAL yet7al el composeur bel numero (kima TP2 / chapitre 3)
    public void appeler(View v) {
        Intent i = new Intent();
        i.setAction(Intent.ACTION_DIAL);
        i.setData(Uri.parse("tel:" + telephone));
        // nthabtou ken famma application tnajem ta3mel el action, sinon Toast (chapitre 3)
        if (i.resolveActivity(getPackageManager()) != null) {
            startActivity(i);
        } else {
            Toast.makeText(this, "Impossible d'appeler : aucune application disponible", Toast.LENGTH_SHORT).show();
        }
    }

    // bouton Localiser : ACTION_VIEW + geo yet7al el carte 3ala el coordonnées GPS (chapitre 3)
    public void localiser(View v) {
        Intent i = new Intent();
        i.setAction(Intent.ACTION_VIEW);
        i.setData(Uri.parse("geo:" + latitude + "," + longitude));
        // nthabtou ken famma application cartes, sinon Toast
        if (i.resolveActivity(getPackageManager()) != null) {
            startActivity(i);
        } else {
            Toast.makeText(this, "Impossible de localiser : aucune application de cartes", Toast.LENGTH_SHORT).show();
        }
    }

    // bouton Demander un devis : ACTION_SENDTO + smsto + sms_body (kima TP2 bedhabet)
    public void demanderDevis(View v) {
        // el message el pré-rempli yetkhtem bel esm el kamel mta3na (Utils.NOM_COMPLET)
        String msg = "Objet : Demande de devis\n\nBonjour,\nJe souhaite obtenir un devis auprès de "
                + nom + " (" + specialite + ").\n\nCordialement,\n" + Utils.NOM_COMPLET;
        Intent i = new Intent();
        i.setAction(Intent.ACTION_SENDTO);
        i.setData(Uri.parse("smsto:" + telephone));
        i.putExtra("sms_body", msg);
        // nthabtou ken famma application messages, sinon Toast
        if (i.resolveActivity(getPackageManager()) != null) {
            startActivity(i);
        } else {
            Toast.makeText(this, "Impossible d'envoyer le message : aucune application disponible", Toast.LENGTH_SHORT).show();
        }
    }
}