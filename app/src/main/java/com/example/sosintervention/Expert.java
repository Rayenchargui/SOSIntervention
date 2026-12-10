package com.example.sosintervention;

// el classe Expert : tjma3 kol el ma3lomet mta3 el 3amel / expert
public class Expert {
    private String nom;
    private String specialite;
    // el tarif b DT fel sa3a
    private double tarifHoraire;
    private String telephone;
    private String email;
    // les coordonnées GPS mta3 el expert
    private double latitude;
    private double longitude;
    // true ken disponible
    private boolean estDisponible;
    // el icone (reference l drawable)
    private int iconeResId;

    // constructeur : ya3mel expert jdid bel valeurs el kol
    public Expert(String nom, String specialite, double tarifHoraire, String telephone,
                  String email, double latitude, double longitude,
                  boolean estDisponible, int iconeResId) {
        this.nom = nom;
        this.specialite = specialite;
        this.tarifHoraire = tarifHoraire;
        this.telephone = telephone;
        this.email = email;
        this.latitude = latitude;
        this.longitude = longitude;
        this.estDisponible = estDisponible;
        this.iconeResId = iconeResId;
    }

    // les getters : bech n9raw el valeurs mel classes lokhra
    public String getNom() { return nom; }
    public String getSpecialite() { return specialite; }
    public double getTarifHoraire() { return tarifHoraire; }
    public String getTelephone() { return telephone; }
    public String getEmail() { return email; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public boolean isEstDisponible() { return estDisponible; }
    public int getIconeResId() { return iconeResId; }
}