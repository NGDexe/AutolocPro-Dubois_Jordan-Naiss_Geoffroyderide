package vehicules;

import interfaces.Maintenable;

/** Utilitaire : tarif x nbJours + 20 EUR de frais fixes. */
public class Utilitaire extends Vehicule implements Maintenable {
    private static final double FRAIS_FIXES = 20.0;

    private double volumeChargement;
    private double capaciteCharge;
    private int kmProchainEntretien;

    /** Constructeur d'initialisation. */
    public Utilitaire(String immat, String marque, String modele,
                      double tarif, double volume, double capacite) {
        super(immat, marque, modele, tarif);

        this.volumeChargement = volume;
        this.capaciteCharge = capacite;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
        System.out.println("Constructeur d'initialisation de Utilitaire appelé");
    }


    /** Constructeur par défaut. */
    public Utilitaire() {
        super();
        this.volumeChargement = 0.0;
        this.capaciteCharge = 0.0;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
        System.out.println("Constructeur par défaut de Utilitaire appelé");
    }

    /** Constructeur de copie. */
    public Utilitaire(Utilitaire u) {
        super(u);
        this.volumeChargement = u.volumeChargement;
        this.capaciteCharge = u.capaciteCharge;
        this.kmProchainEntretien = u.kmProchainEntretien;
        System.out.println("Constructeur de copie de Utilitaire appelé");
    }

    /** Tarif x nbJours + 20 EUR de frais fixes. */
    @Override
    public double calculerTarifLocation(int nbJours) {
        return tarifJournalier * nbJours + FRAIS_FIXES;
    }

    /** Donne la catégorie du véhicule. */
    @Override
    public String getCategorie() {
        return "Utilitaire";
    }

    /** Fixe le kilométrage du prochain entretien. */
    @Override
    public void planifierEntretien(int kmProchainEntretien) {
        this.kmProchainEntretien = kmProchainEntretien;
    }

    /** Indique si le seuil d'entretien est atteint. */
    @Override
    public boolean necessiteEntretien() {
        return kilometrage >= kmProchainEntretien;
    }

    /** Effectue l'entretien et fixe le prochain seuil. */
    @Override
    public void effectuerEntretien() {
        etat = EtatVehicule.EN_MAINTENANCE;
        journaliser("entretien effectué");
        kmProchainEntretien = kilometrage + KM_ENTRE_ENTRETIENS;
        etat = EtatVehicule.DISPONIBLE;
    }

    /** Accesseur de kmProchainEntretien. */
    public int getKmProchainEntretien() {
        return kmProchainEntretien;
    }



    /** Indique si l'utilitaire peut porter ce poids. */
    public boolean peutTransporter(double poidsKg) {
        return poidsKg <= capaciteCharge;
    }

    /** Décrit l'objet sous forme de texte. */
    @Override
    public String toString() {
        return super.toString()
                + " - Volume : " + volumeChargement + " m³"
                + " - Charge maximale : " + capaciteCharge + " kg";
    }

}