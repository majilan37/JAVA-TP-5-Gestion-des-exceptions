package exceptions.ex2;

public class CompteInexistantException extends Exception {
    private String numeroCompte;

    public CompteInexistantException(String numeroCompte) {
        super("Un compte avec ce numero n'existe pas: " + numeroCompte);
        this.numeroCompte = numeroCompte;
    }

    public String getNumeroCompte() {
        return numeroCompte;
    }
}