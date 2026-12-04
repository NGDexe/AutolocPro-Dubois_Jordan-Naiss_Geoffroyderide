package interfaces;

/** Comportement d'un élément qui peut être assuré. */
public interface Assurable {
    double TAUX_BASE_ASSURANCE = 0.03;

    /** Calcule la prime d'assurance journalière. */
    double calculerPrimeAssurance();

    /** Indique si une assurance a été souscrite. */
    boolean estAssure();

    /** Souscrit une assurance et enregistre la franchise. */
    void souscrireAssurance(double montantFranchise);
}