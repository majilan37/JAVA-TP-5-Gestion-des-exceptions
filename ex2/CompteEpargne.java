package exceptions.ex2;

import exceptions.ex1.NombreNegatifException;

public class CompteEpargne extends CompteBancaire {
    private static final int TAUX = 5;

    public CompteEpargne(String numeroCompte, double solde, String nomTitulaire)
            throws CompteDejaExisteException, NombreNegatifException {
        super(numeroCompte, solde, nomTitulaire);
    }

    public void genererInteret() throws NombreNegatifException {
        double solde = super.getSolde();

        depotArgent((solde * TAUX) / 100);
    }

    public static CompteEpargne genererCompteEpargneAleratoire()
            throws CompteDejaExisteException, NombreNegatifException {
        return new CompteEpargne(NUMERO_COMPTES[random.nextInt(NUMERO_COMPTES.length)], random.nextDouble(0, 1000),
                NOMES[random.nextInt(NOMES.length)]);
    }
}
