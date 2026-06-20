package exceptions.ex2;

import exceptions.ex1.NombreNegatifException;

public class CompteCourant extends CompteBancaire {

    public static final double LIMIT_SOLDE_NEGATIF = -50.0;

    public CompteCourant(String numeroCompte, double solde, String nomTitulaire)
            throws CompteDejaExisteException, NombreNegatifException {
        super(numeroCompte, solde, nomTitulaire);
    }

    @Override
    public void retraitArgent(double montant) throws FontsInsuffisantsException, NombreNegatifException {
        super.verifierMontantNegatif(montant);

        double solde = super.getSolde();

        if ((solde - montant) < LIMIT_SOLDE_NEGATIF) {
            throw new FontsInsuffisantsException(solde, montant);
        }

        super.setSolde(solde - montant);
    }

    public static CompteCourant genererCompteCourantAleratoire()
            throws CompteDejaExisteException, NombreNegatifException {
        return new CompteCourant(NUMERO_COMPTES[random.nextInt(NUMERO_COMPTES.length)], random.nextDouble(0, 1000),
                NOMES[random.nextInt(NOMES.length)]);
    }
}
