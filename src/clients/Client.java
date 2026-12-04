package clients;

/** Client de l'agence, identifié par son numéro de permis. */
public class Client {
    private String nom;
    private String prenom;
    private String numeroPermis;
    private String telephone;
    private int anneeNaissance;

    private static int compteurClients = 0;


    /** Constructeur par défaut. */
    public Client() {
        this.nom = "N/A";
        this.prenom = "N/A";
        this.numeroPermis = "N/A";
        this.telephone = "N/A";
        this.anneeNaissance = 2000;

        System.out.println("Constructeur par défaut de Client appelé");
        compteurClients++;
    }

    /** Constructeur d'initialisation. */
    public Client(String nom, String prenom, String numeroPermis,
                  String telephone, int anneeNaissance) {
        this.nom = nom;
        this.prenom = prenom;
        this.numeroPermis = numeroPermis;
        this.telephone = telephone;
        this.anneeNaissance = anneeNaissance;

        System.out.println("Constructeur d'initialisation de Client appelé");
        compteurClients++;
    }

    /** Constructeur de copie. */
    public Client(Client c) {
        if (c == null) {
            throw new IllegalArgumentException("Le client à copier ne peut pas être null");
        }

        this.nom = c.nom;
        this.prenom = c.prenom;
        this.numeroPermis = c.numeroPermis;
        this.telephone = c.telephone;
        this.anneeNaissance = c.anneeNaissance;

        System.out.println("Constructeur de copie de Client appelé");
        compteurClients++;
    }


    /** Calcule l'âge du client. */
    public int calculerAge(int anneeCourante) {
        return anneeCourante - this.anneeNaissance;
    }



    /** Affiche les informations sur la console. */
    public void afficherInfos() {
        System.out.println(
                "Client{nom='" + this.nom
                        + "', prenom='" + this.prenom
                        + "', numeroPermis='" + this.numeroPermis
                        + "', telephone='" + this.telephone
                        + "', anneeNaissance=" + this.anneeNaissance
                        + "}"
        );
    }

    /** Accesseur de nom. */
    public String getNom() {
        return nom;
    }

    /** Accesseur de anneeNaissance. */
    public int getAnneeNaissance() {
        return anneeNaissance;
    }

    /** Accesseur de telephone. */
    public String getTelephone() {
        return telephone;
    }

    /** Accesseur de numeroPermis. */
    public String getNumeroPermis() {
        return numeroPermis;
    }

    /** Accesseur de prenom. */
    public String getPrenom() {
        return prenom;
    }


    /** Mutateur de nom. */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /** Mutateur de anneeNaissance. */
    public void setAnneeNaissance(int anneeNaissance) {
        this.anneeNaissance = anneeNaissance;
    }

    /** Mutateur de telephone. */
    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    /** Mutateur de prenom. */
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }


    /** Accesseur de compteurClients. */
    public static int getCompteurClients() {
        return compteurClients;
    }




    /** Décrit l'objet sous forme de texte. */
    @Override
    public String toString() {
        return String.format(
                "%s %s - Permis : %s - Téléphone : %s - Naissance : %d",
                nom, prenom, numeroPermis, telephone, anneeNaissance
        );
    }



    /** Compare cet objet à un autre. */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Client autre = (Client) obj;
        return this.numeroPermis.equals(autre.numeroPermis);
    }

    /** Calcule un code de hachage cohérent avec equals. */
    @Override
    public int hashCode() {
        return numeroPermis.hashCode();
    }

    /** Donne le taux de remise du client. */
    public double calculerRemise() {
        return 0.0;
    }
}