package exceptions.ex1;

public class EntierNaturel {
    private int val;

    public EntierNaturel(int val) throws NombreNegatifException {
        if (val < 0) {
            throw new NombreNegatifException("Valeur reçois est négatif: ", val);
        }
        this.val = val;
    }

    public int getVal() {
        return val;
    }

    public void setVal(int val) throws NombreNegatifException {
        if (val < 0) {
            throw new NombreNegatifException("Valeur reçois est négatif", val);
        }
        this.val = val;
    }

    public void decrementer() throws NombreNegatifException {
        if (this.val == 0) {
            throw new NombreNegatifException("La valeur est devenue négative après décrémentation", val);
        }
        this.val--;
    }
}
