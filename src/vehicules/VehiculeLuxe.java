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
    }


    public VehiculeLuxe() {
        super();
        this.chauffeurInclus = false;
        this.options = new String[0];
    }

    public VehiculeLuxe(VehiculeLuxe v) {
        super(v);
        this.chauffeurInclus = v.chauffeurInclus;
        this.options = v.options.clone();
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