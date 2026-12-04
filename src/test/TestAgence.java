package test;

import clients.Entreprise;
import clients.Particulier;
import location.AgenceLocation;
import location.ContratLocation;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.VehiculeLuxe;
import vehicules.Voiture;

/** Scénario de test de l'agence. */
public class TestAgence {
    /** Point d'entrée du programme. */
    public static void main(String[] args) {
        AgenceLocation agence = new AgenceLocation(10, 10, 10);

        // ----- Ajout des véhicules -----
        Voiture mercedes = new Voiture("AA-111-BB", "Mercedes", "Classe A", 70.0, 5, "Essence", true);
        Moto ducati = new Moto("AA-222-BB", "Ducati", "Monster", 55.0, 937);
        Utilitaire sprinter = new Utilitaire("AA-333-BB", "Mercedes", "Sprinter", 90.0, 14.0, 1300);
        VehiculeLuxe ferrari = new VehiculeLuxe("AA-444-BB", "Ferrari", "Roma", 600.0, 2, "Essence",
                true, true, new String[]{"Sièges cuir", "Pack carbone"});
        VehiculeLuxe mclaren = new VehiculeLuxe("AA-555-BB", "McLaren", "720S", 700.0, 2, "Essence",
                true, false, new String[]{"Mode Track"});
        VehiculeLuxe lambo = new VehiculeLuxe("AA-666-BB", "Lamborghini", "Huracan", 650.0, 2, "Essence",
                true, true, new String[]{"Échappement sport", "Lift avant"});
        ducati.rouler(12000);   // dépasse le seuil d'entretien

        agence.ajouterVehicule(mercedes);
        agence.ajouterVehicule(ducati);
        agence.ajouterVehicule(sprinter);
        agence.ajouterVehicule(ferrari);
        agence.ajouterVehicule(mclaren);
        agence.ajouterVehicule(lambo);
        agence.ajouterVehicule(new Voiture("AA-111-BB", "Mercedes", "Classe A", 70.0, 5, "Essence", true)); // doublon

        // ----- Ajout des clients -----
        Particulier camille = new Particulier("Lefevre", "Camille", "PER111", "0612345678", 1999, true);
        Particulier yanis = new Particulier("Benali", "Yanis", "PER222", "0698765432", 2001, false);
        Entreprise sophie = new Entreprise("Garnier", "Sophie", "ENT333", "0145678901", 1982,
                "Prestige Events", "98765432100015");
        agence.ajouterClient(camille);
        agence.ajouterClient(yanis);
        agence.ajouterClient(sophie);
        agence.ajouterClient(new Particulier("Moreau", "Lucas", "PER111", "0600000000", 2000, false)); // doublon

        System.out.println("\n--- Flotte ---");
        agence.afficherFlotte();

        System.out.println("\n--- Nombre par catégorie ---");
        agence.compterVehiculesParCategorie();

        // ----- Location -----
        System.out.println("\n--- Location ---");
        ContratLocation c1 = agence.louerVehicule(camille, mercedes, 10, 7);
        System.out.println(c1);
        ContratLocation c2 = agence.louerVehicule(sophie, ferrari, 12, 3);
        System.out.println(c2);
        ContratLocation c3 = agence.louerVehicule(yanis, lambo, 20, 2);
        System.out.println(c3);
        ContratLocation refus = agence.louerVehicule(yanis, ferrari, 15, 2); // déjà louée
        System.out.println("Contrat refusé : " + (refus == null));

        // Polymorphisme : les véhicules loués n'apparaissent plus
        System.out.println("\n--- Véhicules disponibles ---");
        agence.afficherVehiculesDisponibles();

        // ----- Entretien -----
        System.out.println("\n--- Véhicules à entretenir ---");
        agence.afficherVehiculesAEntretenir();
        agence.effectuerEntretien("AA-222-BB");
        System.out.println("Après entretien :");
        agence.afficherVehiculesAEntretenir();

        // ----- Statistiques avant clôture -----
        System.out.println("\n--- Statistiques ---");
        agence.afficherStatistiques();

        // ----- Clôture -----
        System.out.println("\n--- Retour de la Mercedes et de la Lamborghini ---");
        agence.retournerVehicule("AA-111-BB");
        agence.retournerVehicule("AA-666-BB");
        agence.retournerVehicule("AA-111-BB"); // plus de contrat en cours

        System.out.println("\n--- Statistiques après clôture ---");
        agence.afficherStatistiques();

        System.out.println("\n--- Catalogue par catégorie ---");
        agence.afficherCatalogueParCategorie();

        System.out.println("\n--- Historique de Camille Lefevre ---");
        agence.afficherHistoriqueClient("PER111");
    }
}