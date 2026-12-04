package clients;

/** Client professionnel, avec 10 % de remise. */
public class Entreprise extends Client {
    private String raisonSociale;
    private String siret;

    /** Constructeur par défaut. */
    public Entreprise() {
        super();
        this.raisonSociale = "N/A";
        this.siret = "N/A";
        System.out.println("Constructeur par défaut de Entreprise appelé");
    }

    /** Constructeur d'initialisation. */
    public Entreprise(String nom, String prenom, String numeroPermis,
                      String telephone, int anneeNaissance,
                      String raisonSociale, String siret) {
        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        this.raisonSociale = raisonSociale;
        this.siret = siret;
        System.out.println("Constructeur d'initialisation de Entreprise appelé");
    }

    /** Constructeur de copie. */
    public Entreprise(Entreprise e) {
        super(e);
        this.raisonSociale = e.raisonSociale;
        this.siret = e.siret;
        System.out.println("Constructeur de copie de Entreprise appelé");
    }

    /** Accesseur de raisonSociale. */
    public String getRaisonSociale() {
        return raisonSociale;
    }

    /** Mutateur de raisonSociale. */
    public void setRaisonSociale(String raisonSociale) {
        this.raisonSociale = raisonSociale;
    }

    /** Accesseur de siret. */
    public String getSiret() {
        return siret;
    }

    /** Mutateur de siret. */
    public void setSiret(String siret) {
        this.siret = siret;
    }

    /** Donne le taux de remise du client. */
    @Override
    public double calculerRemise() {
        return 0.10;
    }

    /** Décrit l'objet sous forme de texte. */
    @Override
    public String toString() {
        return super.toString()
                + " - Entreprise : " + raisonSociale
                + " - SIRET : " + siret;
    }
}