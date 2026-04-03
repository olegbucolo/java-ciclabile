import org.exercises.java.ciclabile.Ciclabile;

public class App {
    public static void main(String[] args) throws Exception {
        Ciclabile c1 = new Ciclabile(new int[] { 1, 2, 3, 4, 5, 55 });

        while (c1.hasAncoraElementi()) {
            System.out.println(c1.getElementoSuccessivo());
        }
    }
}
