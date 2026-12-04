package interfaces;

/** Comportement d'un véhicule qui nécessite un entretien. */
public interface Maintenable {
    int KM_ENTRE_ENTRETIENS = 10000;

    /** Fixe le kilométrage du prochain entretien. */
    void planifierEntretien(int kmProchainEntretien);

    /** Indique si le seuil d'entretien est atteint. */
    boolean necessiteEntretien();

    /** Effectue l'entretien et fixe le prochain seuil. */
    void effectuerEntretien();
}