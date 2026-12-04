package vehicules;

import interfaces.Maintenable;

/** Voiture de tourisme : tarif dégressif de 10 % à partir de 7 jours. */
public class Voiture extends Vehicule implements Maintenable {
    private int nombrePlaces;
    private String typeCarburant;
    private boolean boiteAutomatique;
    private int kmProchainEntretien;





    /** Constructeur par défaut. */
    public Voiture() {
        super();

        this.nombrePlaces = 5;
        this.typeCarburant = "N/A";
        this.boiteAutomatique = false;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;

        System.out.println("Constructeur par défaut de Voiture appelé");
    }



    /** Constructeur de copie. */
    public Voiture(Voiture v) {
        super(v);

        this.nombrePlaces = v.nombrePlaces;
        this.typeCarburant = v.typeCarburant;
        this.boiteAutomatique = v.boiteAutomatique;
        this.kmProchainEntretien = v.kmProchainEntretien;

        System.out.println("Constructeur de copie de Voiture appelé");
    }



    /** Constructeur d'initialisation. */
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



    /** Tarif x nbJours, avec 10 % de remise si la location dure 7 jours ou plus. */
    @Override
    public double calculerTarifLocation(int nbJours) {
        double montant = tarifJournalier * nbJours;
        if (nbJours >= 7) {
            montant *= 0.9;
        }
        return montant;
    }

    /** Donne la catégorie du véhicule. */
    @Override
    public String getCategorie() {
        return "Voiture";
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

    /** Décrit l'objet sous forme de texte. */
    @Override
    public String toString() {
        return super.toString()
                + " - Places : " + nombrePlaces
                + " - Carburant : " + typeCarburant
                + " - Boîte : " + (boiteAutomatique ? "automatique" : "manuelle");
    }


    /** Accesseur de nombrePlaces. */
    public int getNombrePlaces() {
        return nombrePlaces;
    }

    /** Mutateur de nombrePlaces. */
    public void setNombrePlaces(int nombrePlaces) {
        this.nombrePlaces = nombrePlaces;
    }

    /** Indique si la boîte est automatique. */
    public boolean isBoiteAutomatique() {
        return boiteAutomatique;
    }

    /** Mutateur de boiteAutomatique. */
    public void setBoiteAutomatique(boolean boiteAutomatique) {
        this.boiteAutomatique = boiteAutomatique;
    }

    /** Accesseur de typeCarburant. */
    public String getTypeCarburant() {
        return typeCarburant;
    }

    /** Mutateur de typeCarburant. */
    public void setTypeCarburant(String typeCarburant) {
        this.typeCarburant = typeCarburant;
    }
}