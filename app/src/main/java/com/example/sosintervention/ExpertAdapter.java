package com.example.sosintervention;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

// had el classe heya el adapter mta3 el ListView, tewres men ArrayAdapter (kima MyAdapter fel TP3)
public class ExpertAdapter extends ArrayAdapter<Expert> {

    // el activity eli fiha el ListView (nest7a9ouha bech na3mlou inflate)
    Activity context;
    // el liste mta3 les experts eli bech yetaffichiw
    ArrayList<Expert> items;

    // constructeur : nb3thou lel super el layout mta3 el ligne w el liste (kima TP3)
    ExpertAdapter(Activity c, ArrayList<Expert> a) {
        super(c, R.layout.item_expert, a);
        this.context = c;
        this.items = a;
    }

    // getView tet3ayet mara l kol ligne fel ListView
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        // na7dhrou el inflater bech nbniw el ligne men el XML
        LayoutInflater i = context.getLayoutInflater();

        // njibou el expert mta3 el position hedhi
        Expert e = items.get(position);

        // el 9a3da : ken el expert mouch disponible W tarif mte3ou akther men 50 (strictement)
        // nesta3mlou layout gris (fond gris + tarif a7mer mchatteb), sinon el layout el 3adi
        View element;
        if (!e.isEstDisponible() && e.getTarifHoraire() > 50)
            element = i.inflate(R.layout.item_expert_gris, null);
        else
            element = i.inflate(R.layout.item_expert, null);

        // nlinkiw les composants mta3 el XML bel ids mte3hom
        ImageView icone = (ImageView) element.findViewById(R.id.img_icone_ab);
        TextView nom = (TextView) element.findViewById(R.id.tv_nom_ab);
        TextView specialite = (TextView) element.findViewById(R.id.tv_specialite_ab);
        TextView tarif = (TextView) element.findViewById(R.id.tv_tarif_ab);
        ImageView pastille = (ImageView) element.findViewById(R.id.img_pastille_ab);

        // n3abbiw les données mta3 el expert fel ligne
        icone.setImageResource(e.getIconeResId());
        nom.setText(e.getNom());
        specialite.setText(e.getSpecialite());
        // el tarif yetkteb b format "45 DT/h" men strings.xml
        tarif.setText(context.getString(R.string.tarif_format, e.getTarifHoraire()));

        // pastille khadhra ken disponible, sinon 7amra (kima if/else mta3 TP3)
        if (e.isEstDisponible())
            pastille.setImageResource(R.drawable.pastille_verte);
        else
            pastille.setImageResource(R.drawable.pastille_rouge);

        // nrajj3ou el ligne jehza
        return element;
    }
}