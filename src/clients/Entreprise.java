package clients;

public class Entreprise extends Client {
    private String raisonSociale;
    private String siret;

    public Entreprise() {
        super();
        this.raisonSociale = "N/A";
        this.siret = "N/A";
        System.out.println("Constructeur par défaut de Entreprise appelé");
    }

    public Entreprise(String nom, String prenom, String numeroPermis,
                      String telephone, int anneeNaissance,
                      String raisonSociale, String siret) {
        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        this.raisonSociale = raisonSociale;
        this.siret = siret;
        System.out.println("Constructeur d'initialisation de Entreprise appelé");
    }

    public Entreprise(Entreprise e) {
        super(e);
        this.raisonSociale = e.raisonSociale;
        this.siret = e.siret;
        System.out.println("Constructeur de copie de Entreprise appelé");
    }

    public String getRaisonSociale() {
        return raisonSociale;
    }

    public void setRaisonSociale(String raisonSociale) {
        this.raisonSociale = raisonSociale;
    }

    public String getSiret() {
        return siret;
    }

    public void setSiret(String siret) {
        this.siret = siret;
    }

    @Override
    public double calculerRemise() {
        return 0.10;
    }

    @Override
    public String toString() {
        return super.toString()
                + " - Entreprise : " + raisonSociale
                + " - SIRET : " + siret;
    }
}