package exceptions.ex1;

public class NombreNegatifException extends Exception {
    int valeurErronne;

    public NombreNegatifException() {
    }

    public NombreNegatifException(String message, int valeurErronne) {
        super("NombreNegatifException - " + message + ": " + valeurErronne);
        this.valeurErronne = valeurErronne;
    }

    public int getValeurErronne() {
        return valeurErronne;
    }

}
