package vehicules;

/** Voiture de luxe, avec options et chauffeur éventuel. */
public class VehiculeLuxe extends Voiture {
    private boolean chauffeurInclus;
    private String[] options;


    /** Constructeur d'initialisation. */
    public VehiculeLuxe(String immat, String marque, String modele,
                        double tarif, int places, String carburant,
                        boolean auto, boolean chauffeur, String[] options) {
        super(immat, marque, modele, tarif, places, carburant, auto);

        this.chauffeurInclus = chauffeur;
        this.options = options == null ? new String[0] : options.clone();
        System.out.println("Constructeur d'initialisation de VehiculeLuxe appelé");
    }


    /** Constructeur par défaut. */
    public VehiculeLuxe() {
        super();
        this.chauffeurInclus = false;
        this.options = new String[0];
        System.out.println("Constructeur par défaut de VehiculeLuxe appelé");
    }

    /** Constructeur de copie. */
    public VehiculeLuxe(VehiculeLuxe v) {
        super(v);
        this.chauffeurInclus = v.chauffeurInclus;
        this.options = v.options.clone();
        System.out.println("Constructeur de copie de VehiculeLuxe appelé");
    }



    /** Tarif Voiture (remise de 10 % incluse dès 7 jours) x 1.5, puis + 80 EUR par jour si le chauffeur est inclus. */
    @Override
    public double calculerTarifLocation(int nbJours) {
        double montant = super.calculerTarifLocation(nbJours) * 1.5;
        if (chauffeurInclus) {
            montant += 80.0 * nbJours;
        }
        return montant;
    }

    /** Donne la catégorie du véhicule. */
    @Override
    public String getCategorie() {
        return "VehiculeLuxe";
    }

    /** Décrit l'objet sous forme de texte. */
    @Override
    public String toString() {
        return super.toString()
                + " - Chauffeur : " + (chauffeurInclus ? "oui" : "non")
                + " - Options : " + java.util.Arrays.toString(options);
    }





    /** Indique si le chauffeur est inclus. */
    public boolean isChauffeurInclus() {
        return chauffeurInclus;
    }

    /** Mutateur de chauffeurInclus. */
    public void setChauffeurInclus(boolean chauffeurInclus) {
        this.chauffeurInclus = chauffeurInclus;
    }

    /** Accesseur de options. */
    public String[] getOptions() {
        return options.clone();
    }

    /** Mutateur de options. */
    public void setOptions(String[] options) {
        this.options = options == null ? new String[0] : options.clone();
    }
}