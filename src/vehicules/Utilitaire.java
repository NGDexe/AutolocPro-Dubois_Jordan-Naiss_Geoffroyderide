package vehicules;

public class Utilitaire extends Vehicule {
    private double volumeChargement;
    private double capaciteCharge;

    public Utilitaire(String immat, String marque, String modele,
                      double tarif, double volume, double capacite) {
        super(immat, marque, modele, tarif);

        this.volumeChargement = volume;
        this.capaciteCharge = capacite;
    }


    public Utilitaire() {
        super();
        this.volumeChargement = 0.0;
        this.capaciteCharge = 0.0;
    }

    public Utilitaire(Utilitaire u) {
        super(u);
        this.volumeChargement = u.volumeChargement;
        this.capaciteCharge = u.capaciteCharge;
    }



    public boolean peutTransporter(double poidsKg) {
        return poidsKg <= capaciteCharge;
    }

    @Override
    public String toString() {
        return super.toString()
                + " - Volume : " + volumeChargement + " m³"
                + " - Charge maximale : " + capaciteCharge + " kg";
    }

}