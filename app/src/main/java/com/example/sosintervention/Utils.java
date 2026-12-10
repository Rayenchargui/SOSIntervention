package com.example.sosintervention;

// classe sghira fiha el initiales w el esm mta3na (l'enonce ytalab el cles yebdew bel initiales)
public class Utils {
    // 7ot houni el initiales mte3ek (majuscules) w esmek el kamel
    public static final String INITIALES = "RCLD";
    public static final String NOM_COMPLET = "Rayen Chargui & Louay Dahmen";

    // tarkib el cle : INITIALES + "_" + base  (exemple AB_EXPERT_NOM)
    public static String cle(String base) {
        return INITIALES + "_" + base;
    }
}