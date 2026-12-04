package vehicules;

import interfaces.Maintenable;

/** Moto : tarif x nbJours, sans remise. */
public class Moto extends Vehicule implements Maintenable {
    private int cylindree;
    private int kmProchainEntretien;

    /** Constructeur d'initialisation. */
    public Moto(String immat, String marque, String modele,
                double tarif, int cylindree) {
        super(immat, marque, modele, tarif);
        this.cylindree = cylindree;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
        System.out.println("Constructeur d'initialisation de Moto appelé");
    }


    /** Constructeur par défaut. */
    public Moto() {
        super();
        this.cylindree = 125;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
        System.out.println("Constructeur par défaut de Moto appelé");
    }

    /** Constructeur de copie. */
    public Moto(Moto m) {
        super(m);
        this.cylindree = m.cylindree;
        this.kmProchainEntretien = m.kmProchainEntretien;
        System.out.println("Constructeur de copie de Moto appelé");
    }

    /** Tarif x nbJours (pas de remise pour les motos). */
    @Override
    public double calculerTarifLocation(int nbJours) {
        return tarifJournalier * nbJours;
    }

    /** Donne la catégorie du véhicule. */
    @Override
    public String getCategorie() {
        return "Moto";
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


    /** Indique si la moto exige un permis A2 ou A. */
    public boolean necessitePermisA2OuA() {
        return cylindree > 125;
    }

    /** Décrit l'objet sous forme de texte. */
    @Override
    public String toString() {
        return super.toString()
                + " - Cylindrée : " + cylindree + " cm³";
    }
}