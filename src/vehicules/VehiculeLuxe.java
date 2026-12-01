package vehicules;

public class VehiculeLuxe extends Voiture {
    private boolean chauffeurInclus;
    private String[] options;


    public VehiculeLuxe(String immat, String marque, String modele,
                        double tarif, int places, String carburant,
                        boolean auto, boolean chauffeur, String[] options) {
        super(immat, marque, modele, tarif, places, carburant, auto);

        this.chauffeurInclus = chauffeur;
        this.options = options == null ? new String[0] : options.clone();
        System.out.println("Constructeur d'initialisation de VehiculeLuxe appelé");
    }


    public VehiculeLuxe() {
        super();
        this.chauffeurInclus = false;
        this.options = new String[0];
        System.out.println("Constructeur par défaut de VehiculeLuxe appelé");
    }

    public VehiculeLuxe(VehiculeLuxe v) {
        super(v);
        this.chauffeurInclus = v.chauffeurInclus;
        this.options = v.options.clone();
        System.out.println("Constructeur de copie de VehiculeLuxe appelé");
    }



    /**
     * Tarif Voiture (remise de 10 % incluse dès 7 jours) x 1.5,
     * puis + 80 EUR par jour si le chauffeur est inclus.
     *
     * @param nbJours nombre de jours de location
     * @return le tarif de la location en euros
     */
    @Override
    public double calculerTarifLocation(int nbJours) {
        double montant = super.calculerTarifLocation(nbJours) * 1.5;
        if (chauffeurInclus) {
            montant += 80.0 * nbJours;
        }
        return montant;
    }

    @Override
    public String getCategorie() {
        return "VehiculeLuxe";
    }

    @Override
    public String toString() {
        return super.toString()
                + " - Chauffeur : " + (chauffeurInclus ? "oui" : "non")
                + " - Options : " + java.util.Arrays.toString(options);
    }





    public boolean isChauffeurInclus() {
        return chauffeurInclus;
    }

    public void setChauffeurInclus(boolean chauffeurInclus) {
        this.chauffeurInclus = chauffeurInclus;
    }

    public String[] getOptions() {
        return options.clone();
    }

    public void setOptions(String[] options) {
        this.options = options == null ? new String[0] : options.clone();
    }
}