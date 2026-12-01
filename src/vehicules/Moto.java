package vehicules;

import interfaces.Maintenable;

/**
 * Moto : tarif x nbJours, sans remise.
 */
public class Moto extends Vehicule implements Maintenable {
    private int cylindree;
    private int kmProchainEntretien;

    public Moto(String immat, String marque, String modele,
                double tarif, int cylindree) {
        super(immat, marque, modele, tarif);
        this.cylindree = cylindree;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
        System.out.println("Constructeur d'initialisation de Moto appelé");
    }


    public Moto() {
        super();
        this.cylindree = 125;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
        System.out.println("Constructeur par défaut de Moto appelé");
    }

    public Moto(Moto m) {
        super(m);
        this.cylindree = m.cylindree;
        this.kmProchainEntretien = m.kmProchainEntretien;
        System.out.println("Constructeur de copie de Moto appelé");
    }

    /**
     * Tarif x nbJours (pas de remise pour les motos).
     *
     * @param nbJours nombre de jours de location
     * @return le tarif de la location en euros
     */
    @Override
    public double calculerTarifLocation(int nbJours) {
        return tarifJournalier * nbJours;
    }

    @Override
    public String getCategorie() {
        return "Moto";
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


    public boolean necessitePermisA2OuA() {
        return cylindree > 125;
    }

    @Override
    public String toString() {
        return super.toString()
                + " - Cylindrée : " + cylindree + " cm³";
    }
}