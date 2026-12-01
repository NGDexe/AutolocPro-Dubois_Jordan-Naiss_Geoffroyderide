package vehicules;

import interfaces.Maintenable;

/**
 * Utilitaire : tarif x nbJours + 20 EUR de frais fixes.
 */
public class Utilitaire extends Vehicule implements Maintenable {
    private static final double FRAIS_FIXES = 20.0;

    private double volumeChargement;
    private double capaciteCharge;
    private int kmProchainEntretien;

    public Utilitaire(String immat, String marque, String modele,
                      double tarif, double volume, double capacite) {
        super(immat, marque, modele, tarif);

        this.volumeChargement = volume;
        this.capaciteCharge = capacite;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
        System.out.println("Constructeur d'initialisation de Utilitaire appelé");
    }


    public Utilitaire() {
        super();
        this.volumeChargement = 0.0;
        this.capaciteCharge = 0.0;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
        System.out.println("Constructeur par défaut de Utilitaire appelé");
    }

    public Utilitaire(Utilitaire u) {
        super(u);
        this.volumeChargement = u.volumeChargement;
        this.capaciteCharge = u.capaciteCharge;
        this.kmProchainEntretien = u.kmProchainEntretien;
        System.out.println("Constructeur de copie de Utilitaire appelé");
    }

    /**
     * Tarif x nbJours + 20 EUR de frais fixes.
     *
     * @param nbJours nombre de jours de location
     * @return le tarif de la location en euros
     */
    @Override
    public double calculerTarifLocation(int nbJours) {
        return tarifJournalier * nbJours + FRAIS_FIXES;
    }

    @Override
    public String getCategorie() {
        return "Utilitaire";
    }

    @Override
    public void planifierEntretien(int kmProchainEntretien) {
        this.kmProchainEntretien = kmProchainEntretien;
    }

    @Override
    public boolean necessiteEntretien() {
        return kilometrage >= kmProchainEntretien;
    }

    @Override
    public void effectuerEntretien() {
        etat = EtatVehicule.EN_MAINTENANCE;
        journaliser("entretien effectué");
        kmProchainEntretien = kilometrage + KM_ENTRE_ENTRETIENS;
        etat = EtatVehicule.DISPONIBLE;
    }

    public int getKmProchainEntretien() {
        return kmProchainEntretien;
    }



    public boolean peutTransporter(double poidsKg) {
        return poidsKg <= capaciteCharge;
    }

    @Override
    public String toString() {
        return super.toString()
                + " - Volume : " + volumeChargement + " m³"
                + " - Charge maximale : " + capaciteCharge + " kg";
    }

}