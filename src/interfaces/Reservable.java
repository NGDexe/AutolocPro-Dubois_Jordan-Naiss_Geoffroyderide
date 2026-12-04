package interfaces;

import clients.Client;

/** Comportement d'un élément qui peut être réservé. */
public interface Reservable {
    /** Indique si le véhicule peut être réservé. */
    boolean estDisponiblePourReservation();

    /** Réserve le véhicule, qui passe à l'état LOUE. */
    void reserver(Client client, int dureeJours);

    /** Libère le véhicule, qui redevient DISPONIBLE. */
    void libererReservation();
}