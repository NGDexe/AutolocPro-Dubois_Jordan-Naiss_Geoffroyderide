package test;

import java.util.Scanner;
import vehicules.Vehicule;
import vehicules.Voiture;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.VehiculeLuxe;

public class TestVehicules {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Les trois constructeurs de Vehicule
        Vehicule v1 = new Vehicule();
        System.out.println(v1);

        System.out.print("Marque : ");
        String marque = scanner.nextLine();

        System.out.print("Modèle : ");
        String modele = scanner.nextLine();

        Vehicule v2 = new Vehicule("AB-123-CD", marque, modele, 35.0);
        System.out.println("Avant trajet : " + v2);

        v2.rouler(250);
        System.out.println("Après 250 km : " + v2);

        Vehicule v3 = new Vehicule(v2);
        System.out.println("Copie : " + v3);

        // Égalité
        System.out.println("Même objet : " + (v2 == v3));
        System.out.println("Même immatriculation : " + v2.equals(v3));
        System.out.println("Même hashCode : "
                + (v2.hashCode() == v3.hashCode()));

        Vehicule[] premiersVehicules = {v1, v2, v3};

        for (Vehicule v : premiersVehicules) {
            System.out.println(v);
        }

        // Validation des setters
        v2.setKilometrage(500);
        v2.setTarifJournalier(50.0);
        v2.setKilometrage(-100);
        v2.setTarifJournalier(-20.0);

        System.out.println("Kilométrage après refus : " + v2.getKilometrage());
        System.out.println("Tarif après refus : " + v2.getTarifJournalier());

        // Création des différentes catégories
        Voiture voiture = new Voiture(
                "XY-456-ZZ", "Peugeot", "208", 45.0,
                5, "Essence", true
        );
        voiture.rouler(100);

        Moto moto = new Moto(
                "MO-123-AA", "Yamaha", "MT-07", 60.0, 689
        );
        Moto moto125 = new Moto();

        System.out.println("Permis pour 125 cm³ : "
                + moto125.necessitePermisA2OuA());

        Utilitaire utilitaire = new Utilitaire(
                "UT-456-AA", "Renault", "Master", 80.0, 12.0, 1000.0
        );

        System.out.println("Transport de 800 kg : "
                + utilitaire.peutTransporter(800));
        System.out.println("Transport de 1000 kg : "
                + utilitaire.peutTransporter(1000));
        System.out.println("Transport de 1200 kg : "
                + utilitaire.peutTransporter(1200));

        String[] options = {"Sièges chauffants", "Toit panoramique"};

        VehiculeLuxe luxe = new VehiculeLuxe(
                "LX-789-AA", "Mercedes", "Classe S",
                200.0, 5, "Essence", true, true, options
        );
        luxe.rouler(150);

        VehiculeLuxe copieLuxe = new VehiculeLuxe(luxe);
        System.out.println("Copie luxe : " + copieLuxe);

        // Upcast : chaque objet est utilisé comme un Vehicule
        Vehicule[] flotte = {voiture, moto, utilitaire, luxe};

        System.out.println("\n--- Polymorphisme des véhicules ---");

        for (Vehicule v : flotte) {
            // Appelle le toString correspondant au type réel
            System.out.println(v);

            // Vérification du type, puis downcast
            if (v instanceof Moto) {
                Moto m = (Moto) v;
                System.out.println("Permis A2 ou A : "
                        + m.necessitePermisA2OuA());
            }

            if (v instanceof Utilitaire) {
                Utilitaire u = (Utilitaire) v;
                System.out.println("Peut transporter 800 kg : "
                        + u.peutTransporter(800));
            }

            if (v instanceof VehiculeLuxe) {
                VehiculeLuxe l = (VehiculeLuxe) v;
                System.out.println("Chauffeur inclus : "
                        + l.isChauffeurInclus());
            }
        }

        System.out.println("\nNombre de véhicules : "
                + Vehicule.getCompteurVehicules());

        scanner.close();
    }
}