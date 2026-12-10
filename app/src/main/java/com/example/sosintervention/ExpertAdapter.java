package com.example.sosintervention;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;

// Auteur : Rayen
public class ExpertAdapter extends ArrayAdapter<Expert> {
    private Activity context;

    // Constructeur bech n3addiw el context wel liste mta3 les experts
    public ExpertAdapter(Activity c, ArrayList<Expert> liste) {
        super(c, R.layout.item_expert, liste);
        this.context = c;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        // inflate lel item (kima MyAdapter mta3 TP3)
        LayoutInflater i = context.getLayoutInflater();
        View element = i.inflate(R.layout.item_expert, null);

        // njibou l'expert eli fel position hedhi
        Expert e = getItem(position);

        // nlinkiw les composants mta3 el XML
        ImageView icone = element.findViewById(R.id.img_icone_ab);
        TextView nom = element.findViewById(R.id.tv_nom_ab);
        TextView specialite = element.findViewById(R.id.tv_specialite_ab);
        TextView tarif = element.findViewById(R.id.tv_tarif_ab);
        ImageView pastille = element.findViewById(R.id.img_pastille_ab);

        // n3abbiw les données mta3 kol expert fel ligne mta3ou
        icone.setBackgroundResource(e.getIconeResId());
        nom.setText(e.getNom());
        specialite.setText(e.getSpecialite());
        tarif.setText(context.getString(R.string.tarif_format, e.getTarifHoraire()));

        // pastille verte ken disponible, sinon rouge
        if (e.isEstDisponible()) {
            pastille.setBackgroundResource(R.drawable.pastille_verte);
        } else {
            pastille.setBackgroundResource(R.drawable.pastille_rouge);
        }

        // regle : indisponible W tarif akther men 50 => fond gris + tarif bel a7mer w mchatteb
        if (!e.isEstDisponible() && e.getTarifHoraire() > 50) {
            element.setBackgroundColor(Color.LTGRAY);
            tarif.setTextColor(Color.RED);
            // hedhi bech nchattbou el ktiba mta3 el tarif
            tarif.setPaintFlags(tarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        }

        // nrajj3ou el vue kamla
        return element;
    }
}
