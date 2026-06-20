package exceptions.ex2;

public class CompteDejaExisteException extends Exception {
    private String numeroCompte;

    public CompteDejaExisteException(String numeroCompte) {
        super("Un compte avec ce numero existe déja: " + numeroCompte);
        this.numeroCompte = numeroCompte;
    }

    public String getNumeroCompte() {
        return numeroCompte;
    }
}
