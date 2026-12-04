package location;

import clients.Client;
import interfaces.Maintenable;
import vehicules.EtatVehicule;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.Vehicule;
import vehicules.VehiculeLuxe;
import vehicules.Voiture;

/** Classe de gestion centrale de l'agence : flotte, clients et contrats. */
public class AgenceLocation {

    private Vehicule[] flotte;
    private Client[] clients;
    private ContratLocation[] contrats;
    private int nbVehicules;
    private int nbClients;
    private int nbContrats;

    /** Constructeur par défaut : 50 véhicules, 50 clients et 100 contrats au maximum. */
    public AgenceLocation() {
        this(50, 50, 100);
    }

    /** Crée une agence avec des tableaux de capacité fixe. */
    public AgenceLocation(int capV, int capC, int capCo) {
        this.flotte = new Vehicule[capV];
        this.clients = new Client[capC];
        this.contrats = new ContratLocation[capCo];
        this.nbVehicules = 0;
        this.nbClients = 0;
        this.nbContrats = 0;
    }

    // ---------- Ajouts ----------

    /** Ajoute un véhicule à la flotte. */
    public boolean ajouterVehicule(Vehicule v) {
        if (nbVehicules >= flotte.length) {
            System.out.println("Ajout refusé : la flotte est pleine.");
            return false;
        }
        for (int i = 0; i < nbVehicules; i++) {
            if (flotte[i].equals(v)
                    || flotte[i].getImmatriculation().equalsIgnoreCase(v.getImmatriculation())) {
                System.out.println("Ajout refusé : le véhicule " + v.getImmatriculation() + " existe déjà.");
                return false;
            }
        }
        flotte[nbVehicules] = v;
        nbVehicules++;
        return true;
    }

    /** Ajoute un client. */
    public boolean ajouterClient(Client c) {
        if (nbClients >= clients.length) {
            System.out.println("Ajout refusé : le tableau de clients est plein.");
            return false;
        }
        if (rechercherClientParPermis(c.getNumeroPermis()) != null) {
            System.out.println("Ajout refusé : le permis " + c.getNumeroPermis() + " existe déjà.");
            return false;
        }
        clients[nbClients] = c;
        nbClients++;
        return true;
    }

    // ---------- Recherches ----------

    /** Recherche un véhicule par son immatriculation. */
    public Vehicule rechercherParImmatriculation(String immat) {
        for (int i = 0; i < nbVehicules; i++) {
            if (flotte[i].getImmatriculation().equalsIgnoreCase(immat)) {
                return flotte[i];
            }
        }
        return null;
    }

    /** Recherche un client par son numéro de permis. */
    public Client rechercherClientParPermis(String numeroPermis) {
        for (int i = 0; i < nbClients; i++) {
            if (clients[i].getNumeroPermis().equalsIgnoreCase(numeroPermis)) {
                return clients[i];
            }
        }
        return null;
    }

    // ---------- Location / retour ----------

    /** Crée et enregistre un contrat si le véhicule est disponible. */
    public ContratLocation louerVehicule(Client c, Vehicule v, int dateDebut, int duree) {
        if (!v.estDisponiblePourReservation()) {
            System.out.println("Location refusée : le véhicule " + v.getImmatriculation()
                    + " est " + v.getEtat() + ".");
            return null;
        }
        if (nbContrats >= contrats.length) {
            System.out.println("Location refusée : le tableau de contrats est plein.");
            return null;
        }
        ContratLocation contrat = new ContratLocation(c, v, dateDebut, duree);
        contrats[nbContrats] = contrat;
        nbContrats++;
        return contrat;
    }

    /** Clôture le contrat en cours du véhicule. */
    public boolean retournerVehicule(String immat) {
        for (int i = 0; i < nbContrats; i++) {
            if (!contrats[i].isCloture()
                    && contrats[i].getVehicule().getImmatriculation().equalsIgnoreCase(immat)) {
                contrats[i].cloturerContrat();
                return true;
            }
        }
        System.out.println("Aucun contrat en cours pour le véhicule " + immat + ".");
        return false;
    }

    // ---------- Affichages ----------

    /** Affiche tous les véhicules (toString() polymorphe). */
    public void afficherFlotte() {
        for (int i = 0; i < nbVehicules; i++) {
            System.out.println(flotte[i]);
        }
    }

    /** Affiche les véhicules disponibles. */
    public void afficherVehiculesDisponibles() {
        for (int i = 0; i < nbVehicules; i++) {
            if (flotte[i].isDisponible()) {
                System.out.println(flotte[i]);
            }
        }
    }

    /** Affiche les véhicules Maintenable dont necessiteEntretien() est vrai. */
    public void afficherVehiculesAEntretenir() {
        for (int i = 0; i < nbVehicules; i++) {
            if (flotte[i] instanceof Maintenable) {
                Maintenable m = (Maintenable) flotte[i];
                if (m.necessiteEntretien()) {
                    System.out.println(flotte[i]);
                }
            }
        }
    }

    /** Effectue l'entretien d'un véhicule s'il est Maintenable. */
    public boolean effectuerEntretien(String immat) {
        Vehicule v = rechercherParImmatriculation(immat);
        if (v == null) {
            System.out.println("Véhicule " + immat + " introuvable.");
            return false;
        }
        if (!(v instanceof Maintenable)) {
            System.out.println("Le véhicule " + immat + " n'est pas Maintenable.");
            return false;
        }
        if (v.getEtat() == EtatVehicule.LOUE) {
            System.out.println("Entretien refusé : le véhicule " + immat + " est LOUE.");
            return false;
        }
        ((Maintenable) v).effectuerEntretien();
        return true;
    }

    /** Compte les véhicules de chaque sous-type avec instanceof. */
    public void compterVehiculesParCategorie() {
        int nbVoitures = 0;
        int nbMotos = 0;
        int nbUtilitaires = 0;
        int nbLuxe = 0;

        for (int i = 0; i < nbVehicules; i++) {
            // VehiculeLuxe est testé avant Voiture car un VehiculeLuxe EST UNE Voiture
            if (flotte[i] instanceof VehiculeLuxe) {
                nbLuxe++;
            } else if (flotte[i] instanceof Voiture) {
                nbVoitures++;
            } else if (flotte[i] instanceof Moto) {
                nbMotos++;
            } else if (flotte[i] instanceof Utilitaire) {
                nbUtilitaires++;
            }
        }

        System.out.println("Voitures : " + nbVoitures);
        System.out.println("Motos : " + nbMotos);
        System.out.println("Utilitaires : " + nbUtilitaires);
        System.out.println("Véhicules de luxe : " + nbLuxe);
    }

    /** Affiche les véhicules regroupés selon getCategorie(). */
    public void afficherCatalogueParCategorie() {
        for (int i = 0; i < nbVehicules; i++) {
            String categorie = flotte[i].getCategorie();

            // On n'affiche une catégorie que la première fois qu'on la rencontre
            boolean dejaAffichee = false;
            for (int j = 0; j < i; j++) {
                if (flotte[j].getCategorie().equals(categorie)) {
                    dejaAffichee = true;
                }
            }

            if (!dejaAffichee) {
                System.out.println("--- " + categorie + " ---");
                for (int k = i; k < nbVehicules; k++) {
                    if (flotte[k].getCategorie().equals(categorie)) {
                        System.out.println(flotte[k]);
                    }
                }
            }
        }
    }

    /** Affiche le chiffre d'affaires (contrats clôturés), le taux d'occupation et le nombre de véhicules à réviser. */
    public void afficherStatistiques() {
        double chiffreAffaires = 0.0;
        for (int i = 0; i < nbContrats; i++) {
            if (contrats[i].isCloture()) {
                chiffreAffaires += contrats[i].calculerMontantTotal();
            }
        }

        int nbLoues = 0;
        int nbAReviser = 0;
        for (int i = 0; i < nbVehicules; i++) {
            if (flotte[i].getEtat() == EtatVehicule.LOUE) {
                nbLoues++;
            }
            if (flotte[i] instanceof Maintenable && ((Maintenable) flotte[i]).necessiteEntretien()) {
                nbAReviser++;
            }
        }

        double tauxOccupation = 0.0;
        if (nbVehicules > 0) {
            tauxOccupation = (double) nbLoues / nbVehicules * 100;
        }

        System.out.printf("Chiffre d'affaires : %.2f %s%n", chiffreAffaires, Vehicule.DEVISE);
        System.out.printf("Taux d'occupation : %.1f %% (%d/%d)%n", tauxOccupation, nbLoues, nbVehicules);
        System.out.println("Véhicules à réviser : " + nbAReviser);
    }

    /** Liste les contrats d'un client */
    public void afficherHistoriqueClient(String numeroPermis) {
        for (int i = 0; i < nbContrats; i++) {
            if (contrats[i].getClient().getNumeroPermis().equalsIgnoreCase(numeroPermis)) {
                System.out.println(contrats[i]);
            }
        }
    }

    /** Décrit l'agence par son nombre de véhicules, de clients et de contrats. */
    @Override
    public String toString() {
        return "Agence - Véhicules : " + nbVehicules
                + " - Clients : " + nbClients
                + " - Contrats : " + nbContrats;
    }
}