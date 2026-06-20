package exceptions.ex1;

public class Main {
    public static void main(String[] args) throws NombreNegatifException {
        try {
            EntierNaturel entier = new EntierNaturel(1);

            entier.setVal(0);
            entier.decrementer();
        } catch (NombreNegatifException e) {
            System.out.println(e.getMessage());
        }

        EntierNaturel entier2 = new EntierNaturel(5);

        entier2.setVal(10);
        entier2.decrementer();
        entier2.setVal(0);
        entier2.setVal(-5);

    }
}
