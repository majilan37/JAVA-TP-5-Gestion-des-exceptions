package exceptions.ex2;

public class FontsInsuffisantsException extends Exception {
    private double solde;
    private double montant;

    public FontsInsuffisantsException(double solde, double montant) {
        super(String.format("Impossible de retrait montant: %.2f , vous avez %.2f ", montant, solde));
        this.solde = solde;
        this.montant = montant;
    }

    public double getSolde() {
        return solde;
    }

    public double getMontant() {
        return montant;
    }
}
