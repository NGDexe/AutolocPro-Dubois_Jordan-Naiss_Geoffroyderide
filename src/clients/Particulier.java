package clients;

/** Client particulier, avec 5 % de remise. */
public class Particulier extends Client {
    private boolean estAssurePlusUnAn;

    /** Constructeur par défaut. */
    public Particulier() {
        super();
        this.estAssurePlusUnAn = false;
        System.out.println("Constructeur par défaut de Particulier appelé");
    }

    /** Constructeur d'initialisation. */
    public Particulier(String nom, String prenom, String numeroPermis,
                       String telephone, int anneeNaissance,
                       boolean estAssurePlusUnAn) {
        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        this.estAssurePlusUnAn = estAssurePlusUnAn;
        System.out.println("Constructeur d'initialisation de Particulier appelé");
    }

    /** Constructeur de copie. */
    public Particulier(Particulier p) {
        super(p);
        this.estAssurePlusUnAn = p.estAssurePlusUnAn;
        System.out.println("Constructeur de copie de Particulier appelé");
    }

    /** Indique si le client est assuré depuis plus d'un an. */
    public boolean isEstAssurePlusUnAn() {
        return estAssurePlusUnAn;
    }

    /** Mutateur de estAssurePlusUnAn. */
    public void setEstAssurePlusUnAn(boolean estAssurePlusUnAn) {
        this.estAssurePlusUnAn = estAssurePlusUnAn;
    }

    /** Donne le taux de remise du client. */
    @Override
    public double calculerRemise() {
        return 0.05;
    }

    /** Décrit l'objet sous forme de texte. */
    @Override
    public String toString() {
        return super.toString()
                + " - Assuré depuis plus d'un an : "
                + (estAssurePlusUnAn ? "oui" : "non");
    }
}