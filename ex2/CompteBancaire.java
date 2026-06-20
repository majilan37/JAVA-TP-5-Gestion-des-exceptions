package exceptions.ex2;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import exceptions.ex1.NombreNegatifException;

public class CompteBancaire {
    protected static final Random random = new Random();
    protected static final String[] NOMES = {
            "Christopher Brown", "James Rodriguez", "Linda Davis", "Robert Brown", "Nancy Moore",
            "John Jackson", "Susan Johnson", "James Williams", "Michael Davis", "Thomas Martin",
            "James Moore", "Michael Moore", "Susan Davis", "Joseph Jackson", "William Smith",
            "Matthew Garcia", "Daniel Wilson", "David Rodriguez", "Robert Miller", "Matthew Hernandez",
            "Patricia Williams", "Richard Brown", "Barbara Lopez", "Karen Rodriguez", "Michael Johnson",
            "William Martinez", "Daniel Miller", "Mark Lopez", "David Williams", "Anthony Martinez",
            "David Garcia", "Daniel Brown", "Matthew Smith", "William Jones", "Matthew Gonzalez",
            "Michael Jackson", "Matthew Taylor", "Patricia Hernandez", "Charles Martinez", "Susan Miller",
            "Robert Williams", "Richard Martin", "Sarah Williams", "Thomas Miller", "James Garcia",
            "Nancy Moore", "Elizabeth Gonzalez", "Joseph Smith", "William Davis", "Mark Wilson"

    };

    protected static final String[] NUMERO_COMPTES = {
            "400123456789", "510987654321", "305112233445", "620556677889", "102938475610",
            "748392019283", "859403125162", "293847561029", "938475610293", "546372819023",
            "123456789012", "234567890123", "345678901234", "456789012345", "567890123456",
            "678901234567", "789012345678", "890123456789", "901234567890", "112233445566",
            "223344556677", "334455667788", "445566778899", "556677889900", "667788990011",
            "778899001122", "889900112233", "990011223344", "121234345656", "232345456767",
            "343456567878", "454567678989", "565678789090", "676789890101", "787890901212",
            "898901012323", "909012123434", "101023234545", "987654321098", "876543210987",
            "765432109876", "654321098765", "543210987654", "432109876543", "321098765432",
            "210987654321", "109876543210", "111122223333", "444455556666", "777788889999"

    };

    private String numeroCompte;
    private double solde;
    private String nomTitulaire;

    private static Map<String, CompteBancaire> compteBancaires;

    static {
        compteBancaires = new HashMap<>();
    }

    public CompteBancaire(String numeroCompte, double solde, String nomTitulaire)
            throws CompteDejaExisteException, NombreNegatifException {
        verifierCompteDejaExist(numeroCompte);
        verifierMontantNegatif(solde);

        this.numeroCompte = numeroCompte;
        this.solde = solde;
        this.nomTitulaire = nomTitulaire;

        compteBancaires.put(numeroCompte, this);
    }

    protected static void verifierCompteDejaExist(String numeroCompte) throws CompteDejaExisteException {
        boolean dejaExiste = compteBancaires.containsKey(numeroCompte);

        if (dejaExiste) {
            throw new CompteDejaExisteException(numeroCompte);
        }
    }

    protected static void verifierCompteInexistant(String numeroCompte) throws CompteInexistantException {
        boolean dejaExiste = compteBancaires.containsKey(numeroCompte);

        if (!dejaExiste) {
            throw new CompteInexistantException(numeroCompte);
        }
    }

    protected void verifierSoldeInsuffisant(double montant) throws FontsInsuffisantsException {
        if (montant > this.solde) {
            throw new FontsInsuffisantsException(solde, montant);
        }
    }

    protected void verifierMontantNegatif(double montant) throws NombreNegatifException {
        if (montant < 0) {
            throw new NombreNegatifException("Montant négatif", (int) montant);
        }
    }

    public static void supprimerCompte(String numeroCompte) {
        compteBancaires.remove(numeroCompte);
    }

    public String getNomTitulaire() {
        return nomTitulaire;
    }

    public String getNumeroCompte() {
        return numeroCompte;
    }

    public double getSolde() {
        return solde;
    }

    protected void setSolde(double solde) {
        this.solde = solde;
    }

    public void depotArgent(double montant) throws NombreNegatifException {
        verifierMontantNegatif(montant);

        this.solde += montant;
    }

    public void retraitArgent(double montant) throws FontsInsuffisantsException, NombreNegatifException {
        verifierSoldeInsuffisant(montant);
        verifierMontantNegatif(montant);

        this.solde -= montant;
    }

    public void transfaireArgent(CompteBancaire destination, double montant)
            throws FontsInsuffisantsException, NombreNegatifException, CompteInexistantException {

        verifierMontantNegatif(montant);
        verifierCompteInexistant(this.numeroCompte);
        verifierCompteInexistant(destination.getNumeroCompte());

        this.retraitArgent(montant);
        destination.depotArgent(montant);
    }

    @Override
    public String toString() {
        return "{ CompteBancaire ( numeroCompte: %s ) }".formatted(numeroCompte);
    }
}
