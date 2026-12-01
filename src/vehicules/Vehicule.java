package vehicules;

import clients.Client;
import interfaces.Assurable;
import interfaces.Reservable;

/**
 * Classe abstraite représentant un véhicule de l'agence.
 */
public abstract class Vehicule implements Assurable, Reservable {

    protected String immatriculation;
    protected String marque;
    protected String modele;
    protected int kilometrage;
    protected double tarifJournalier;
    protected EtatVehicule etat;

    private double franchise;
    private boolean assure;

    private static int compteurVehicules = 0;

    /**
     * Devise utilisée pour tous les montants.
     */
    public static final String DEVISE = "EUR";

    public Vehicule() {
        this.immatriculation = "N/A";
        this.marque = "N/A";
        this.modele = "N/A";
        this.kilometrage = 0;
        this.tarifJournalier = 0.0;
        this.etat = EtatVehicule.DISPONIBLE;
        this.franchise = 0.0;
        this.assure = false;

        System.out.println("Constructeur par défaut appelé");
        compteurVehicules++;
    }

    public Vehicule(String immat, String marque, String modele, double tarif) {
        this.immatriculation = immat;
        this.marque = marque;
        this.modele = modele;
        this.kilometrage = 0;
        this.tarifJournalier = tarif;
        this.etat = EtatVehicule.DISPONIBLE;
        this.franchise = 0.0;
        this.assure = false;

        System.out.println("Constructeur d'initialisation appelé");
        compteurVehicules++;
    }

    protected Vehicule(Vehicule v) {
        if (v == null) {
            throw new IllegalArgumentException("Le véhicule à copier ne peut pas être null");
        }

        this.immatriculation = v.immatriculation;
        this.marque = v.marque;
        this.modele = v.modele;
        this.kilometrage = v.kilometrage;
        this.tarifJournalier = v.tarifJournalier;
        this.etat = v.etat;
        this.franchise = v.franchise;
        this.assure = v.assure;

        System.out.println("Constructeur de copie appelé");
        compteurVehicules++;
    }

    // ---------- Méthodes abstraites ----------

    /**
     * Calcule le tarif de location selon la catégorie du véhicule.
     */
    public abstract double calculerTarifLocation(int nbJours);

    /**
     * Retourne le nom de la catégorie du véhicule.
     */
    public abstract String getCategorie();

    // ---------- Méthode concrète protégée ----------

    /**
     * Affiche un message de log uniforme sur la console.
     */
    protected void journaliser(String action) {
        System.out.println("[LOG] " + getCategorie() + " " + immatriculation + " : " + action);
    }

    // ---------- Méthodes d'instance ----------

    /**
     * Ajoute des kilomètres au compteur.
     */
    public void rouler(int km) {
        this.kilometrage += km;
    }

    /**
     * Affiche l'état complet du véhicule.
     */
    public void afficherInfos() {
        System.out.println(
                "Vehicule{immatriculation='" + this.immatriculation
                        + "', marque='" + this.marque
                        + "', modele='" + this.modele
                        + "', km=" + this.kilometrage
                        + ", tarif=" + this.tarifJournalier
                        + ", etat=" + this.etat
                        + "}"
        );
    }

    // ---------- Assurable ----------

    @Override
    public double calculerPrimeAssurance() {
        return TAUX_BASE_ASSURANCE * tarifJournalier;
    }

    @Override
    public boolean estAssure() {
        return assure;
    }

    @Override
    public void souscrireAssurance(double montantFranchise) {
        this.franchise = montantFranchise;
        this.assure = true;
    }

    // ---------- Reservable ----------

    @Override
    public boolean estDisponiblePourReservation() {
        return etat == EtatVehicule.DISPONIBLE;
    }

    /**
     * Réserve le véhicule. Refusé si le véhicule est LOUE ou EN_MAINTENANCE.
     *
     * @param client     client qui réserve
     * @param dureeJours durée de la réservation en jours
     */
    @Override
    public void reserver(Client client, int dureeJours) {
        if (!estDisponiblePourReservation()) {
            System.out.println("Réservation impossible : véhicule " + etat);
            return;
        }
        this.etat = EtatVehicule.LOUE;
    }

    @Override
    public void libererReservation() {
        this.etat = EtatVehicule.DISPONIBLE;
    }

    // ---------- Getters / Setters ----------

    public String getImmatriculation() {
        return immatriculation;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getModele() {
        return modele;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }

    public int getKilometrage() {
        return kilometrage;
    }

    public void setKilometrage(int kilometrage) {
        if (kilometrage < 0) {
            System.out.println("Erreur : le kilométrage ne peut pas être négatif.");
            return;
        }
        this.kilometrage = kilometrage;
    }

    public double getTarifJournalier() {
        return tarifJournalier;
    }

    public void setTarifJournalier(double tarifJournalier) {
        if (tarifJournalier < 0) {
            System.out.println("Erreur : le tarif ne peut pas être négatif.");
            return;
        }
        this.tarifJournalier = tarifJournalier;
    }

    public EtatVehicule getEtat() {
        return etat;
    }

    public void setEtat(EtatVehicule etat) {
        this.etat = etat;
    }

    /**
     * @return true si l'état est DISPONIBLE
     */
    public boolean isDisponible() {
        return etat == EtatVehicule.DISPONIBLE;
    }

    public double getFranchise() {
        return franchise;
    }

    public static int getCompteurVehicules() {
        return compteurVehicules;
    }

    // ---------- Redéfinitions ----------

    @Override
    public String toString() {
        return String.format(
                "[%s] %s %s - %d km - %.2f %s/jour - %s",
                immatriculation, marque, modele, kilometrage,
                tarifJournalier, DEVISE, etat
        );
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Vehicule autre = (Vehicule) obj;
        return this.immatriculation.equals(autre.immatriculation);
    }

    @Override
    public int hashCode() {
        return immatriculation.hashCode();
    }
}