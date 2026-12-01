package vehicules;

import interfaces.Maintenable;

/**
 * Voiture de tourisme : tarif dégressif de 10 % à partir de 7 jours.
 */
public class Voiture extends Vehicule implements Maintenable {
    private int nombrePlaces;
    private String typeCarburant;
    private boolean boiteAutomatique;
    private int kmProchainEntretien;





    public Voiture() {
        super();

        this.nombrePlaces = 5;
        this.typeCarburant = "N/A";
        this.boiteAutomatique = false;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;

        System.out.println("Constructeur par défaut de Voiture appelé");
    }



    public Voiture(Voiture v) {
        super(v);

        this.nombrePlaces = v.nombrePlaces;
        this.typeCarburant = v.typeCarburant;
        this.boiteAutomatique = v.boiteAutomatique;
        this.kmProchainEntretien = v.kmProchainEntretien;

        System.out.println("Constructeur de copie de Voiture appelé");
    }



    public Voiture(String immat, String marque, String modele,
                   double tarif, int places, String carburant,
                   boolean auto) {
        super(immat, marque, modele, tarif);

        this.nombrePlaces = places;
        this.typeCarburant = carburant;
        this.boiteAutomatique = auto;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;

        System.out.println("Constructeur d'initialisation de Voiture appelé");



    }



    /**
     * Tarif x nbJours, avec 10 % de remise si la location dure 7 jours ou plus.
     *
     * @param nbJours nombre de jours de location
     * @return le tarif de la location en euros
     */
    @Override
    public double calculerTarifLocation(int nbJours) {
        double montant = tarifJournalier * nbJours;
        if (nbJours >= 7) {
            montant *= 0.9;
        }
        return montant;
    }

    @Override
    public String getCategorie() {
        return "Voiture";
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

    @Override
    public String toString() {
        return super.toString()
                + " - Places : " + nombrePlaces
                + " - Carburant : " + typeCarburant
                + " - Boîte : " + (boiteAutomatique ? "automatique" : "manuelle");
    }


    public int getNombrePlaces() {
        return nombrePlaces;
    }

    public void setNombrePlaces(int nombrePlaces) {
        this.nombrePlaces = nombrePlaces;
    }

    public boolean isBoiteAutomatique() {
        return boiteAutomatique;
    }

    public void setBoiteAutomatique(boolean boiteAutomatique) {
        this.boiteAutomatique = boiteAutomatique;
    }

    public String getTypeCarburant() {
        return typeCarburant;
    }

    public void setTypeCarburant(String typeCarburant) {
        this.typeCarburant = typeCarburant;
    }
}