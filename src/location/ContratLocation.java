package location;

import clients.Client;
import vehicules.Vehicule;
import vehicules.Voiture;

/** Contrat de location reliant un client, un véhicule et une période. */
public class ContratLocation {

    private Client client;
    private Vehicule vehicule;
    private int dateDebut;
    private int dureeJours;
    private boolean cloture;

    /** Constructeur par défaut : contrat d'un jour avec un client et une voiture par défaut. */
    public ContratLocation() {
        this(new Client(), new Voiture(), 1, 1);
    }

    /** Crée le contrat et réserve le véhicule. La disponibilité du véhicule est vérifiée au préalable par l'agence. */
    public ContratLocation(Client c, Vehicule v, int dateDebut, int dureeJours) {
        this.client = c;
        this.vehicule = v;
        this.dateDebut = dateDebut;
        this.dureeJours = dureeJours;
        this.cloture = false;

        vehicule.reserver(client, dureeJours);
    }

    /** Calcule le montant total du contrat, remise client appliquée. */
    public double calculerMontantTotal() {
        return vehicule.calculerTarifLocation(dureeJours) * (1 - client.calculerRemise());
    }

    /** Clôture le contrat et libère le véhicule. */
    public void cloturerContrat() {
        this.cloture = true;
        vehicule.libererReservation();
    }

    /** Accesseur de client. */
    public Client getClient() {
        return client;
    }

    /** Accesseur de vehicule. */
    public Vehicule getVehicule() {
        return vehicule;
    }

    /** Accesseur de dateDebut. */
    public int getDateDebut() {
        return dateDebut;
    }

    /** Accesseur de dureeJours. */
    public int getDureeJours() {
        return dureeJours;
    }

    /** Indique si le contrat est clôturé. */
    public boolean isCloture() {
        return cloture;
    }

    /** Décrit l'objet sous forme de texte. */
    @Override
    public String toString() {
        return String.format(
                "Contrat [%s %s - %s] jour %d, %d jour(s) - %.2f %s - %s",
                client.getNom(), client.getPrenom(), vehicule.getImmatriculation(),
                dateDebut, dureeJours, calculerMontantTotal(), Vehicule.DEVISE,
                cloture ? "CLOTURE" : "EN COURS"
        );
    }

    /** Deux contrats sont égaux s'ils ont le même client, le même véhicule et la même date de début. */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        ContratLocation autre = (ContratLocation) obj;
        return this.client.equals(autre.client)
                && this.vehicule.equals(autre.vehicule)
                && this.dateDebut == autre.dateDebut;
    }

    /** Calcule un code de hachage cohérent avec equals. */
    @Override
    public int hashCode() {
        return java.util.Objects.hash(client, vehicule, dateDebut);
    }
}