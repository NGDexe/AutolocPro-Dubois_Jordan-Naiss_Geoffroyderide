package vehicules;

public class Moto extends Vehicule {
    private int cylindree;

    public Moto(String immat, String marque, String modele,
                double tarif, int cylindree) {
        super(immat, marque, modele, tarif);
        this.cylindree = cylindree;
    }


    public Moto() {
        super();
        this.cylindree = 125;
    }

    public Moto(Moto m) {
        super(m);
        this.cylindree = m.cylindree;
    }


    public boolean necessitePermisA2OuA() {
        return cylindree > 125;
    }

    @Override
    public String toString() {
        return super.toString()
                + " - Cylindrée : " + cylindree + " cm³";
    }
}