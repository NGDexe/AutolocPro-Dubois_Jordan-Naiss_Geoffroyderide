package test;

import clients.Client;
import clients.Particulier;
import clients.Entreprise;

/** Tests des clients. */
public class TestClients {
    /** Point d'entrée du programme. */
    public static void main(String[] args) {
        // Constructeur par défaut
        Client c1 = new Client();
        c1.afficherInfos();

        // Constructeur d'initialisation
        Client c2 = new Client(
                "Dupont", "Paul", "ABC123", "0601020304", 2000
        );
        c2.afficherInfos();
        System.out.println("Âge : " + c2.calculerAge(2026) + " ans");

        // Constructeur de copie
        Client c3 = new Client(c2);
        c3.afficherInfos();
        System.out.println("Âge de la copie : "
                + c3.calculerAge(2026) + " ans");

        // Égalité et hashCode
        System.out.println("Même objet : " + (c2 == c3));
        System.out.println("Même permis : " + c2.equals(c3));
        System.out.println("Même hashCode : "
                + (c2.hashCode() == c3.hashCode()));

        // Classes filles
        Particulier particulier = new Particulier(
                "Martin", "Julie", "DEF456", "0611223344", 1998, true
        );

        Entreprise entreprise = new Entreprise(
                "Durand", "Marc", "GHI789", "0655667788", 1985,
                "Transport Express", "12345678900012"
        );

        // Upcast : les classes filles sont utilisées comme des Client
        Client[] clients = {c2, particulier, entreprise};

        System.out.println("\n--- Clients et remises ---");

        for (Client client : clients) {
            System.out.println(client);
            System.out.println("Remise : "
                    + (client.calculerRemise() * 100) + " %");
        }

        System.out.println("\nNombre de clients : "
                + Client.getCompteurClients());
    }
}