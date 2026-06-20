package exceptions.ex2;

import exceptions.ex1.NombreNegatifException;

public class Main {

    public static void main(String[] args) {
        testerCreationCompte();
        testerDepot();
        testerRetraitCompteEpargne();
        testerRetraitCompteCourant();
        testerTransfert();
        testerGenerationInteret();
    }

    private static void afficherTitre(String titre) {
        System.out.println("\n==================================================");
        System.out.println(titre);
        System.out.println("==================================================");
    }

    private static void testerCreationCompte() {
        afficherTitre("TESTER LA CREATION DES COMPTES");

        // Création normale
        try {
            CompteCourant cc = new CompteCourant("CC1001", 500, "Ahmed");
            CompteEpargne ce = new CompteEpargne("CE1001", 1000, "Sara");

            System.out.println("Création normale réussie :");
            System.out.println("CompteCourant -> " + cc.getNumeroCompte() + ", solde = " + cc.getSolde());
            System.out.println("CompteEpargne -> " + ce.getNumeroCompte() + ", solde = " + ce.getSolde());
        } catch (Exception e) {
            System.out.println("ERREUR inattendue pendant la création normale : " + e.getMessage());
        }

        // Test solde négatif à la création
        try {
            System.out.println("\nTest création avec solde négatif :");
            CompteCourant ccNegatif = new CompteCourant("CC1002", -100, "Youssef");
            System.out.println("ERREUR: ce compte n'aurait pas dû être créé -> " + ccNegatif);
        } catch (NombreNegatifException e) {
            System.out.println("OK - NombreNegatifException capturée : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("ERREUR inattendue : " + e.getMessage());
        }

        // Test numéro de compte déjà existant
        try {
            System.out.println("\nTest création avec numéro de compte déjà existant :");
            CompteEpargne premier = new CompteEpargne("CE_DUP", 300, "Ali");
            CompteEpargne second = new CompteEpargne("CE_DUP", 400, "Fatima");

            System.out.println("ERREUR: le deuxième compte n'aurait pas dû être créé -> " + second);
        } catch (CompteDejaExisteException e) {
            System.out.println("OK - CompteDejaExisteException capturée : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("ERREUR inattendue : " + e.getMessage());
        }
    }

    private static void testerDepot() {
        afficherTitre("TESTER LE DEPOT D'ARGENT");

        try {
            CompteCourant cc = new CompteCourant("CC2001", 200, "Khalid");
            CompteEpargne ce = new CompteEpargne("CE2001", 300, "Imane");

            System.out.println("Avant dépôt:");
            System.out.println("CompteCourant solde = " + cc.getSolde());
            System.out.println("CompteEpargne solde = " + ce.getSolde());

            cc.depotArgent(100);
            ce.depotArgent(50);

            System.out.println("\nAprès dépôt valide:");
            System.out.println("CompteCourant solde = " + cc.getSolde()); // 300
            System.out.println("CompteEpargne solde = " + ce.getSolde()); // 350
        } catch (Exception e) {
            System.out.println("ERREUR inattendue pendant dépôt valide : " + e.getMessage());
        }

        // Dépôt négatif
        try {
            CompteCourant cc = new CompteCourant("CC2002", 100, "Omar");

            System.out.println("\nTest dépôt négatif:");
            cc.depotArgent(-20);

            System.out.println("ERREUR: le dépôt négatif aurait dû échouer.");
        } catch (NombreNegatifException e) {
            System.out.println("OK - NombreNegatifException capturée : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("ERREUR inattendue : " + e.getMessage());
        }
    }

    private static void testerRetraitCompteEpargne() {
        afficherTitre("TESTER LE RETRAIT D'ARGENT - COMPTE EPARGNE");

        // Retrait valide
        try {
            CompteEpargne ce = new CompteEpargne("CE3001", 500, "Nadia");

            System.out.println("Avant retrait valide, solde = " + ce.getSolde());
            ce.retraitArgent(200);
            System.out.println("Après retrait de 200, solde = " + ce.getSolde()); // 300
        } catch (Exception e) {
            System.out.println("ERREUR inattendue pendant retrait valide : " + e.getMessage());
        }

        // Retrait avec fonds insuffisants
        try {
            CompteEpargne ce = new CompteEpargne("CE3002", 100, "Salma");

            System.out.println("\nTest retrait avec fonds insuffisants:");
            ce.retraitArgent(200);

            System.out.println("ERREUR: le retrait aurait dû échouer.");
        } catch (FontsInsuffisantsException e) {
            System.out.println("OK - FontsInsuffisantsException capturée : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("ERREUR inattendue : " + e.getMessage());
        }

        // Retrait négatif
        try {
            CompteEpargne ce = new CompteEpargne("CE3003", 400, "Amina");

            System.out.println("\nTest retrait négatif:");
            ce.retraitArgent(-10);

            System.out.println("ERREUR: le retrait négatif aurait dû échouer.");
        } catch (NombreNegatifException e) {
            System.out.println("OK - NombreNegatifException capturée : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("ERREUR inattendue : " + e.getMessage());
        }
    }

    private static void testerRetraitCompteCourant() {
        afficherTitre("TESTER LE RETRAIT D'ARGENT - COMPTE COURANT");

        // Retrait normal
        try {
            CompteCourant cc = new CompteCourant("CC4001", 200, "Hassan");

            System.out.println("Avant retrait normal, solde = " + cc.getSolde());
            cc.retraitArgent(50);
            System.out.println("Après retrait de 50, solde = " + cc.getSolde()); // 150
        } catch (Exception e) {
            System.out.println("ERREUR inattendue pendant retrait normal : " + e.getMessage());
        }

        // Retrait avec découvert autorisé
        try {
            CompteCourant cc = new CompteCourant("CC4002", 20, "Meryem");

            System.out.println("\nAvant retrait avec découvert autorisé, solde = " + cc.getSolde());
            cc.retraitArgent(40); // 20 - 40 = -20 -> autorisé
            System.out.println("Après retrait de 40, solde = " + cc.getSolde()); // -20
        } catch (Exception e) {
            System.out.println("ERREUR inattendue pendant découvert autorisé : " + e.getMessage());
        }

        // Retrait dépassant la limite du découvert
        try {
            CompteCourant cc = new CompteCourant("CC4003", 20, "Yassine");

            System.out.println("\nTest retrait dépassant la limite du découvert:");
            cc.retraitArgent(100); // 20 - 100 = -80 < -50 -> exception attendue

            System.out.println("ERREUR: le retrait aurait dû échouer.");
        } catch (FontsInsuffisantsException e) {
            System.out.println("OK - FontsInsuffisantsException capturée : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("ERREUR inattendue : " + e.getMessage());
        }

        // Retrait négatif
        try {
            CompteCourant cc = new CompteCourant("CC4004", 100, "Karim");

            System.out.println("\nTest retrait négatif sur compte courant:");
            cc.retraitArgent(-30);

            System.out.println("ERREUR: le retrait négatif aurait dû échouer.");
        } catch (NombreNegatifException e) {
            System.out.println("OK - NombreNegatifException capturée : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("ERREUR inattendue : " + e.getMessage());
        }
    }

    private static void testerTransfert() {
        afficherTitre("TESTER LE TRANSFERT D'ARGENT");

        // Transfert valide
        try {
            CompteCourant source = new CompteCourant("CC5001", 500, "Hamza");
            CompteEpargne destination = new CompteEpargne("CE5001", 100, "Siham");

            System.out.println("Avant transfert valide:");
            System.out.println("Source solde = " + source.getSolde());
            System.out.println("Destination solde = " + destination.getSolde());

            source.transfaireArgent(destination, 200);

            System.out.println("\nAprès transfert de 200:");
            System.out.println("Source solde = " + source.getSolde()); // 300
            System.out.println("Destination solde = " + destination.getSolde()); // 300
        } catch (Exception e) {
            System.out.println("ERREUR inattendue pendant transfert valide : " + e.getMessage());
        }

        // Transfert avec montant négatif
        try {
            CompteCourant source = new CompteCourant("CC5002", 400, "Anas");
            CompteEpargne destination = new CompteEpargne("CE5002", 100, "Lina");

            System.out.println("\nTest transfert avec montant négatif:");
            source.transfaireArgent(destination, -50);

            System.out.println("ERREUR: le transfert négatif aurait dû échouer.");
        } catch (NombreNegatifException e) {
            System.out.println("OK - NombreNegatifException capturée : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("ERREUR inattendue : " + e.getMessage());
        }

        // Transfert avec fonds insuffisants
        try {
            CompteEpargne source = new CompteEpargne("CE5003", 100, "Rania");
            CompteCourant destination = new CompteCourant("CC5003", 50, "Mehdi");

            System.out.println("\nTest transfert avec fonds insuffisants:");
            source.transfaireArgent(destination, 300);

            System.out.println("ERREUR: le transfert aurait dû échouer.");
        } catch (FontsInsuffisantsException e) {
            System.out.println("OK - FontsInsuffisantsException capturée : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("ERREUR inattendue : " + e.getMessage());
        }

        // Transfert vers un compte supprimé / inexistant
        try {
            CompteCourant source = new CompteCourant("CC5004", 500, "Younes");
            CompteEpargne destination = new CompteEpargne("CE5004", 100, "Nora");

            // On supprime le compte destination du registre
            CompteBancaire.supprimerCompte(destination.getNumeroCompte());

            System.out.println("\nTest transfert vers un compte inexistant:");
            source.transfaireArgent(destination, 50);

            System.out.println("ERREUR: le transfert aurait dû échouer.");
        } catch (CompteInexistantException e) {
            System.out.println("OK - CompteInexistantException capturée : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("ERREUR inattendue : " + e.getMessage());
        }
    }

    private static void testerGenerationInteret() {
        afficherTitre("TESTER LA GENERATION D'INTERET");

        try {
            CompteEpargne ce = new CompteEpargne("CE6001", 1000, "Asmae");

            System.out.println("Avant génération d'intérêt, solde = " + ce.getSolde());
            ce.genererInteret();
            System.out.println("Après génération d'intérêt, solde = " + ce.getSolde()); // 1050 si taux = 5%
        } catch (Exception e) {
            System.out.println("ERREUR inattendue pendant génération d'intérêt : " + e.getMessage());
        }
    }
}