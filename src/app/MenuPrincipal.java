package app;

import clients.Client;
import clients.Entreprise;
import clients.Particulier;
import java.util.Scanner;
import location.AgenceLocation;
import location.ContratLocation;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.Vehicule;
import vehicules.VehiculeLuxe;
import vehicules.Voiture;

/** Menu console de l'application AutoLoc Pro. */
public class MenuPrincipal {
    private static final Scanner scanner = new Scanner(System.in);
    private static final AgenceLocation agence = new AgenceLocation(50, 50, 100);

    /** Point d'entrée du programme. */
    public static void main(String[] args) {
        chargerDonneesDemo();

        int choix;
        do {
            afficherMenu();
            choix = lireEntier("Votre choix : ", 0, 10);

            switch (choix) {
                case 1:
                    ajouterVehicule();
                    break;
                case 2:
                    ajouterClient();
                    break;
                case 3:
                    louerVehicule();
                    break;
                case 4:
                    retournerVehicule();
                    break;
                case 5:
                    agence.afficherFlotte();
                    break;
                case 6:
                    agence.afficherVehiculesDisponibles();
                    break;
                case 7:
                    agence.afficherVehiculesAEntretenir();
                    break;
                case 8:
                    agence.effectuerEntretien(lireTexte("Immatriculation : "));
                    break;
                case 9:
                    agence.afficherStatistiques();
                    break;
                case 10:
                    agence.afficherCatalogueParCategorie();
                    break;
                default:
                    System.out.println("Au revoir !");
            }

            if (choix != 0) {
                System.out.print("\nAppuyez sur Entrée pour revenir au menu...");
                scanner.nextLine();
            }
        } while (choix != 0);

        scanner.close();
    }

    /** Crée et affiche les clients et véhicules de démonstration. */
    private static void chargerDonneesDemo() {
        Client particulier = new Particulier("Lefevre", "Camille", "PER111",
                "0612345678", 1999, true);
        Client entreprise = new Entreprise("Garnier", "Sophie", "ENT333",
                "0145678901", 1982, "Prestige Events", "98765432100015");
        agence.ajouterClient(particulier);
        agence.ajouterClient(entreprise);

        Moto moto = new Moto("AA-222-BB", "Ducati", "Monster", 55.0, 937);
        moto.rouler(12000);

        agence.ajouterVehicule(new Voiture("AA-111-BB", "Mercedes", "Classe A",
                70.0, 5, "Essence", true));
        agence.ajouterVehicule(moto);
        agence.ajouterVehicule(new Utilitaire("AA-333-BB", "Mercedes", "Sprinter",
                90.0, 14.0, 1300.0));
        agence.ajouterVehicule(new VehiculeLuxe("AA-444-BB", "Ferrari", "Roma",
                600.0, 2, "Essence", true, true,
                new String[]{"Sièges cuir", "Pack carbone"}));
        agence.ajouterVehicule(new Voiture("AA-555-BB", "Renault", "Clio",
                35.0, 5, "Diesel", false));

        System.out.println("\n--- Clients ---");
        System.out.println(particulier);
        System.out.println(entreprise);
        System.out.println("\n--- Flotte ---");
        agence.afficherFlotte();
    }

    /** Affiche les options du menu. */
    private static void afficherMenu() {
        System.out.println("\n========== AUTOLOC PRO ==========");
        System.out.println("1. Ajouter un véhicule");
        System.out.println("2. Ajouter un client");
        System.out.println("3. Louer un véhicule");
        System.out.println("4. Retourner un véhicule");
        System.out.println("5. Afficher la flotte complète");
        System.out.println("6. Afficher les véhicules disponibles");
        System.out.println("7. Afficher les véhicules à entretenir");
        System.out.println("8. Effectuer l'entretien d'un véhicule");
        System.out.println("9. Afficher les statistiques de l'agence");
        System.out.println("10. Afficher le catalogue par catégorie");
        System.out.println("0. Quitter");
    }

    /** Demande les informations d'un véhicule et l'ajoute à l'agence. */
    private static void ajouterVehicule() {
        int type = lireEntier("1. Voiture  2. Moto  3. Utilitaire  4. Luxe : ", 1, 4);
        String immat = lireTexte("Immatriculation : ");
        String marque = lireTexte("Marque : ");
        String modele = lireTexte("Modèle : ");
        double tarif = lireDecimal("Tarif journalier : ");

        Vehicule vehicule;
        if (type == 2) {
            int cylindree = lireEntier("Cylindrée (cm³) : ", 1, Integer.MAX_VALUE);
            vehicule = new Moto(immat, marque, modele, tarif, cylindree);
        } else if (type == 3) {
            double volume = lireDecimal("Volume de chargement (m³) : ");
            double capacite = lireDecimal("Capacité de charge (kg) : ");
            vehicule = new Utilitaire(immat, marque, modele, tarif, volume, capacite);
        } else {
            int places = lireEntier("Nombre de places : ", 1, Integer.MAX_VALUE);
            String carburant = lireTexte("Carburant : ");
            boolean auto = lireOuiNon("Boîte automatique");
            if (type == 1) {
                vehicule = new Voiture(immat, marque, modele, tarif, places, carburant, auto);
            } else {
                boolean chauffeur = lireOuiNon("Chauffeur inclus");
                String[] options = lireTexte("Options (séparées par des virgules) : ").split(",");
                vehicule = new VehiculeLuxe(immat, marque, modele, tarif, places, carburant,
                        auto, chauffeur, options);
            }
        }

        if (agence.ajouterVehicule(vehicule)) {
            System.out.println("Véhicule ajouté.");
        }
    }

    /** Demande les informations d'un client et l'ajoute à l'agence. */
    private static void ajouterClient() {
        int type = lireEntier("1. Particulier  2. Entreprise : ", 1, 2);
        String nom = lireTexte("Nom : ");
        String prenom = lireTexte("Prénom : ");
        String permis = lireTexte("Numéro de permis : ");
        String telephone = lireTexte("Téléphone : ");
        int annee = lireEntier("Année de naissance : ", 1900, 2026);

        Client client;
        if (type == 1) {
            boolean assure = lireOuiNon("Assuré depuis plus d'un an");
            client = new Particulier(nom, prenom, permis, telephone, annee, assure);
        } else {
            String raisonSociale = lireTexte("Raison sociale : ");
            String siret = lireTexte("SIRET : ");
            client = new Entreprise(nom, prenom, permis, telephone, annee, raisonSociale, siret);
        }

        if (agence.ajouterClient(client)) {
            System.out.println("Client ajouté.");
        }
    }

    /** Demande le client, le véhicule et la période, puis crée la location. */
    private static void louerVehicule() {
        Client client = agence.rechercherClientParPermis(lireTexte("Numéro de permis du client : "));
        if (client == null) {
            System.out.println("Client introuvable.");
            return;
        }

        Vehicule vehicule = agence.rechercherParImmatriculation(lireTexte("Immatriculation : "));
        if (vehicule == null) {
            System.out.println("Véhicule introuvable.");
            return;
        }

        int dateDebut = lireEntier("Jour de début (1 à 365) : ", 1, 365);
        int duree = lireEntier("Durée en jours : ", 1, 365);

        ContratLocation contrat = agence.louerVehicule(client, vehicule, dateDebut, duree);
        if (contrat != null) {
            System.out.println(contrat);
        }
    }

    /** Demande une immatriculation et clôture la location en cours. */
    private static void retournerVehicule() {
        if (agence.retournerVehicule(lireTexte("Immatriculation : "))) {
            System.out.println("Véhicule retourné, contrat clôturé.");
        }
    }

    /** Lit un entier et redemande tant que la saisie est invalide. */
    private static int lireEntier(String message, int min, int max) {
        while (true) {
            System.out.print(message);
            if (scanner.hasNextInt()) {
                int valeur = scanner.nextInt();
                scanner.nextLine();
                if (valeur >= min && valeur <= max) {
                    return valeur;
                }
            } else {
                scanner.nextLine();
            }
            System.out.println("Saisie invalide, recommencez.");
        }
    }

    /** Lit un nombre positif et redemande tant que la saisie est invalide. */
    private static double lireDecimal(String message) {
        while (true) {
            System.out.print(message);
            if (scanner.hasNextDouble()) {
                double valeur = scanner.nextDouble();
                scanner.nextLine();
                if (valeur >= 0) {
                    return valeur;
                }
            } else {
                scanner.nextLine();
            }
            System.out.println("Saisie invalide, recommencez.");
        }
    }

    /** Lit un texte non vide. */
    private static String lireTexte(String message) {
        String texte;
        do {
            System.out.print(message);
            texte = scanner.nextLine().trim();
        } while (texte.isEmpty());
        return texte;
    }

    /** Pose une question à laquelle on répond par 1 ou 0. */
    private static boolean lireOuiNon(String message) {
        return lireEntier(message + " (1 = oui, 0 = non) : ", 0, 1) == 1;
    }
}
