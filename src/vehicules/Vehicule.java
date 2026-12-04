package vehicules;

import clients.Client;
import interfaces.Assurable;
import interfaces.Reservable;

/** Classe abstraite représentant un véhicule de l'agence. */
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

    /** Devise utilisée pour tous les montants. */
    public static final String DEVISE = "EUR";

    /** Constructeur par défaut. */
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

    /** Constructeur d'initialisation. */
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

    /** Constructeur de copie. */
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

    /** Calcule le tarif de location selon la catégorie du véhicule. */
    public abstract double calculerTarifLocation(int nbJours);

    /** Retourne le nom de la catégorie du véhicule. */
    public abstract String getCategorie();

    // ---------- Méthode concrète protégée ----------

    /** Affiche un message de log uniforme sur la console. */
    protected void journaliser(String action) {
        System.out.println("[LOG] " + getCategorie() + " " + immatriculation + " : " + action);
    }

    // ---------- Méthodes d'instance ----------

    /** Ajoute des kilomètres au compteur. */
    public void rouler(int km) {
        this.kilometrage += km;
    }

    /** Affiche l'état complet du véhicule. */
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

    /** Calcule la prime d'assurance journalière. */
    @Override
    public double calculerPrimeAssurance() {
        return TAUX_BASE_ASSURANCE * tarifJournalier;
    }

    /** Indique si une assurance a été souscrite. */
    @Override
    public boolean estAssure() {
        return assure;
    }

    /** Souscrit une assurance et enregistre la franchise. */
    @Override
    public void souscrireAssurance(double montantFranchise) {
        this.franchise = montantFranchise;
        this.assure = true;
    }

    // ---------- Reservable ----------

    /** Indique si le véhicule peut être réservé. */
    @Override
    public boolean estDisponiblePourReservation() {
        return etat == EtatVehicule.DISPONIBLE;
    }

    /** Réserve le véhicule. Refusé si le véhicule est LOUE ou EN_MAINTENANCE. */
    @Override
    public void reserver(Client client, int dureeJours) {
        if (!estDisponiblePourReservation()) {
            System.out.println("Réservation impossible : véhicule " + etat);
            return;
        }
        this.etat = EtatVehicule.LOUE;
    }

    /** Libère le véhicule, qui redevient DISPONIBLE. */
    @Override
    public void libererReservation() {
        this.etat = EtatVehicule.DISPONIBLE;
    }

    // ---------- Getters / Setters ----------

    /** Accesseur de immatriculation. */
    public String getImmatriculation() {
        return immatriculation;
    }

    /** Accesseur de marque. */
    public String getMarque() {
        return marque;
    }

    /** Mutateur de marque. */
    public void setMarque(String marque) {
        this.marque = marque;
    }

    /** Accesseur de modele. */
    public String getModele() {
        return modele;
    }

    /** Mutateur de modele. */
    public void setModele(String modele) {
        this.modele = modele;
    }

    /** Accesseur de kilometrage. */
    public int getKilometrage() {
        return kilometrage;
    }

    /** Mutateur de kilometrage. */
    public void setKilometrage(int kilometrage) {
        if (kilometrage < 0) {
            System.out.println("Erreur : le kilométrage ne peut pas être négatif.");
            return;
        }
        this.kilometrage = kilometrage;
    }

    /** Accesseur de tarifJournalier. */
    public double getTarifJournalier() {
        return tarifJournalier;
    }

    /** Mutateur de tarifJournalier. */
    public void setTarifJournalier(double tarifJournalier) {
        if (tarifJournalier < 0) {
            System.out.println("Erreur : le tarif ne peut pas être négatif.");
            return;
        }
        this.tarifJournalier = tarifJournalier;
    }

    /** Accesseur de etat. */
    public EtatVehicule getEtat() {
        return etat;
    }

    /** Mutateur de etat. */
    public void setEtat(EtatVehicule etat) {
        this.etat = etat;
    }

    /** Indique si le véhicule est disponible. */
    public boolean isDisponible() {
        return etat == EtatVehicule.DISPONIBLE;
    }

    /** Accesseur de franchise. */
    public double getFranchise() {
        return franchise;
    }

    /** Accesseur de compteurVehicules. */
    public static int getCompteurVehicules() {
        return compteurVehicules;
    }

    // ---------- Redéfinitions ----------

    /** Décrit l'objet sous forme de texte. */
    @Override
    public String toString() {
        return String.format(
                "[%s] %s %s - %d km - %.2f %s/jour - %s",
                immatriculation, marque, modele, kilometrage,
                tarifJournalier, DEVISE, etat
        );
    }

    /** Compare cet objet à un autre. */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Vehicule autre = (Vehicule) obj;
        return this.immatriculation.equals(autre.immatriculation);
    }

    /** Calcule un code de hachage cohérent avec equals. */
    @Override
    public int hashCode() {
        return immatriculation.hashCode();
    }
}