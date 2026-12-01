package location;

import clients.Client;
import vehicules.Vehicule;

/**Contrat de location reliant un client, un véhicule et une période.*/
public class ContratLocation {

    private Client client;
    private Vehicule vehicule;
    private int dateDebut;
    private int dureeJours;
    private boolean cloture;

    /**
     * Crée le contrat et réserve le véhicule.
     * La disponibilité du véhicule est vérifiée au préalable par l'agence.
     */
    public ContratLocation(Client c, Vehicule v, int dateDebut, int dureeJours) {
        this.client = c;
        this.vehicule = v;
        this.dateDebut = dateDebut;
        this.dureeJours = dureeJours;
        this.cloture = false;

        vehicule.reserver(client, dureeJours);
    }

    /**
     * Calcule le montant total du contrat, remise client appliquée.
     */
    public double calculerMontantTotal() {
        return vehicule.calculerTarifLocation(dureeJours) * (1 - client.calculerRemise());
    }

    /**
     * Clôture le contrat et libère le véhicule.
     */
    public void cloturerContrat() {
        this.cloture = true;
        vehicule.libererReservation();
    }

    public Client getClient() {
        return client;
    }

    public Vehicule getVehicule() {
        return vehicule;
    }

    public int getDateDebut() {
        return dateDebut;
    }

    public int getDureeJours() {
        return dureeJours;
    }

    public boolean isCloture() {
        return cloture;
    }

    @Override
    public String toString() {
        return String.format(
                "Contrat [%s %s - %s] jour %d, %d jour(s) - %.2f %s - %s",
                client.getNom(), client.getPrenom(), vehicule.getImmatriculation(),
                dateDebut, dureeJours, calculerMontantTotal(), Vehicule.DEVISE,
                cloture ? "CLOTURE" : "EN COURS"
        );
    }

    /**
     * Deux contrats sont égaux s'ils ont le même client, le même véhicule et la même date de début.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        ContratLocation autre = (ContratLocation) obj;
        return this.client.equals(autre.client)
                && this.vehicule.equals(autre.vehicule)
                && this.dateDebut == autre.dateDebut;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(client, vehicule, dateDebut);
    }
}