package test;

import java.util.Scanner;
import interfaces.Maintenable;
import vehicules.Vehicule;
import vehicules.Voiture;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.VehiculeLuxe;

/** Tests des véhicules. */
public class TestVehicules {
    /** Point d'entrée du programme. */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Voiture v1 = new Voiture();
        v1.afficherInfos();

        System.out.print("Marque : ");
        String marque = scanner.nextLine();

        System.out.print("Modèle : ");
        String modele = scanner.nextLine();

        Voiture v2 = new Voiture("AB-123-CD", marque, modele, 35.0,
                5, "Essence", false);
        System.out.print("Avant trajet : ");
        v2.afficherInfos();

        v2.rouler(250);
        System.out.print("Après 250 km : ");
        v2.afficherInfos();

        Voiture v3 = new Voiture(v2);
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

        System.out.println("\n--- Tarifs de location (3 jours / 7 jours) ---");
        for (Vehicule v : flotte) {
            System.out.printf("%s %s : %.2f %s / %.2f %s%n",
                    v.getCategorie(), v.getImmatriculation(),
                    v.calculerTarifLocation(3), Vehicule.DEVISE,
                    v.calculerTarifLocation(7), Vehicule.DEVISE);
        }

        System.out.println("\n--- Assurance ---");
        System.out.println("Assurée avant : " + voiture.estAssure());
        voiture.souscrireAssurance(500.0);
        System.out.println("Assurée après : " + voiture.estAssure()
                + " - franchise : " + voiture.getFranchise()
                + " - prime/jour : " + voiture.calculerPrimeAssurance());

        System.out.println("\n--- Réservation ---");
        moto.reserver(null, 3);
        System.out.println("État après réservation : " + moto.getEtat());
        moto.reserver(null, 2);
        moto.libererReservation();
        System.out.println("État après libération : " + moto.getEtat());

        System.out.println("\n--- Maintenance ---");
        utilitaire.rouler(12000);
        for (Vehicule v : flotte) {
            if (v instanceof Maintenable) {
                Maintenable m = (Maintenable) v;
                if (m.necessiteEntretien()) {
                    System.out.println("À entretenir : " + v);
                    m.effectuerEntretien();
                    System.out.println("Encore à entretenir : "
                            + m.necessiteEntretien());
                }
            }
        }

        System.out.println("\nNombre de véhicules : "
                + Vehicule.getCompteurVehicules());

        scanner.close();
    }
}