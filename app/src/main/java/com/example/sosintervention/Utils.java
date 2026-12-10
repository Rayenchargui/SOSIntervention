package com.example.sosintervention;

// Auteur : Rayen Chargui & Louay Dahmen
public class Utils {
    // El initiales mte3na bel majuscule (Rayen Chargui / Louay Dahmen)
    public static final String INITIALES = "RCLD";
    // Esmna el kamel lel signature fel message mte3 el devis
    public static final String NOM_COMPLET = "Rayen Chargui & Louay Dahmen";

    // Tarkib el cle mte3 putExtra : INITIALES + "_" + base (exemple : RCLD_EXPERT_NOM)
    public static String cle(String base) {
        return INITIALES + "_" + base;
    }
}