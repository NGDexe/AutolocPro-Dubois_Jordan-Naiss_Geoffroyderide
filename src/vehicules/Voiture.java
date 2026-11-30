package vehicules;

public class Voiture extends Vehicule {
    private int nombrePlaces;
    private String typeCarburant;
    private boolean boiteAutomatique;





    public Voiture() {
        super();

        this.nombrePlaces = 5;
        this.typeCarburant = "N/A";
        this.boiteAutomatique = false;
    }



    public Voiture(Voiture v) {
        super(v);

        this.nombrePlaces = v.nombrePlaces;
        this.typeCarburant = v.typeCarburant;
        this.boiteAutomatique = v.boiteAutomatique;
    }



    public Voiture(String immat, String marque, String modele,
                   double tarif, int places, String carburant,
                   boolean auto) {
        super(immat, marque, modele, tarif);

        this.nombrePlaces = places;
        this.typeCarburant = carburant;
        this.boiteAutomatique = auto;



    }



    @Override
    public String toString() {
        return super.toString()
                + " - Places : " + nombrePlaces
                + " - Carburant : " + typeCarburant
                + " - Boîte : " + (boiteAutomatique ? "automatique" : "manuelle");
    }


    public int getNombrePlaces() {
        return nombrePlaces;
    }

    public void setNombrePlaces(int nombrePlaces) {
        this.nombrePlaces = nombrePlaces;
    }

    public boolean isBoiteAutomatique() {
        return boiteAutomatique;
    }

    public void setBoiteAutomatique(boolean boiteAutomatique) {
        this.boiteAutomatique = boiteAutomatique;
    }

    public String getTypeCarburant() {
        return typeCarburant;
    }

    public void setTypeCarburant(String typeCarburant) {
        this.typeCarburant = typeCarburant;
    }
}