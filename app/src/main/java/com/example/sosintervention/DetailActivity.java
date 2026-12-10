package com.example.sosintervention;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;


public class DetailActivity extends AppCompatActivity {
    // les variables eli bech nkhobbiw fihom les infos mta3 l'expert
    private String nom, specialite, telephone, email;
    private double tarif, latitude, longitude;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // na9ra el extras li jew men MainActivity
        Intent in = getIntent();
        nom = in.getStringExtra(Utils.cle("EXPERT_NOM"));
        specialite = in.getStringExtra(Utils.cle("EXPERT_SPECIALITE"));
        tarif = in.getDoubleExtra(Utils.cle("EXPERT_TARIF"), 0);
        telephone = in.getStringExtra(Utils.cle("EXPERT_TELEPHONE"));
        email = in.getStringExtra(Utils.cle("EXPERT_EMAIL"));
        latitude = in.getDoubleExtra(Utils.cle("EXPERT_LATITUDE"), 0);
        longitude = in.getDoubleExtra(Utils.cle("EXPERT_LONGITUDE"), 0);
        boolean dispo = in.getBooleanExtra(Utils.cle("EXPERT_DISPONIBLE"), false);
        int icone = in.getIntExtra(Utils.cle("EXPERT_ICONE"), 0);
        int position = in.getIntExtra(Utils.cle("EXPERT_POSITION"), 0);
        int total = in.getIntExtra(Utils.cle("EXPERT_TOTAL"), 0);

        // nlinkiw les composants mta3 el layout activity_detail.xml
        ImageView img = findViewById(R.id.img_icone_detail_ab);
        TextView tvNom = findViewById(R.id.tv_nom_detail_ab);
        TextView tvSpec = findViewById(R.id.tv_specialite_detail_ab);
        TextView tvTarif = findViewById(R.id.tv_tarif_detail_ab);
        TextView tvDispo = findViewById(R.id.tv_dispo_detail_ab);
        TextView tvTel = findViewById(R.id.tv_tel_detail_ab);
        TextView tvEmail = findViewById(R.id.tv_email_detail_ab);
        TextView tvRang = findViewById(R.id.tv_rang_ab);

        // n3abbiw l'interface bel les données eli jina bihom
        img.setBackgroundResource(icone);
        tvNom.setText(nom);
        tvSpec.setText(specialite);
        tvTarif.setText(getString(R.string.tarif_format, tarif));

        // nchoufou ken disponible wala le bech nektbou el statut
        if (dispo) {
            tvDispo.setText("Disponible");
        } else {
            tvDispo.setText("Indisponible");
        }

        tvTel.setText(telephone);
        tvEmail.setText(email);
        // naffichiw el rang mta3ou fel liste (exemple : 1 / 12)
        tvRang.setText(getString(R.string.rang_format, position, total));
    }

    // bouton Appeler : dialer m3ebbi bel numero
    public void appeler(View v) {
        // n7adhrou intent implicite bech n7ellou l'application mta3 el appel
        Intent i = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + telephone));
        // nthabtou ken fama app tnajjem t7ell el appel fel telifoun
        if (i.resolveActivity(getPackageManager()) != null) {
            startActivity(i);
        } else {
            Toast.makeText(this, "Aucune application d'appel disponible", Toast.LENGTH_LONG).show();
        }
    }

    // bouton Localiser : maps 3la les coordonnées GPS
    public void localiser(View v) {
        // n7ellou Google Maps 3al latitude wel longitude mta3 l'expert
        Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse("geo:" + latitude + "," + longitude));
        // nthabtou ken fama application mta3 cartes mawjouda
        if (i.resolveActivity(getPackageManager()) != null) {
            startActivity(i);
        } else {
            Toast.makeText(this, "Aucune application de cartes disponible", Toast.LENGTH_LONG).show();
        }
    }

    // bouton Demander un devis : email (destinataire, sujet, corps yetkhtem bel esm el kamel)
    public void demanderDevis(View v) {
        // n7adhrou intent mta3 mail (ACTION_SENDTO bech y7ell ken les apps mta3 email)
        Intent i = new Intent(Intent.ACTION_SENDTO);
        i.setData(Uri.parse("mailto:" + email));
        i.putExtra(Intent.EXTRA_SUBJECT, "Demande de devis - " + specialite);
        i.putExtra(Intent.EXTRA_TEXT, "Bonjour,\n\nJe souhaite obtenir un devis auprès de "
                + nom + " (" + specialite + ").\n\nCordialement,\n" + Utils.NOM_COMPLET);

        // nthabtou ken fama Gmail wala ay app email okhra w nab3thou
        if (i.resolveActivity(getPackageManager()) != null) {
            startActivity(i);
        } else {
            Toast.makeText(this, "Aucune application e-mail disponible", Toast.LENGTH_LONG).show();
        }
    }
}