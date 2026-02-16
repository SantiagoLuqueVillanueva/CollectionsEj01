import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {
        ArrayList<String> partner = new ArrayList<>();

        partner.add("Ana");
        partner.add("Pedro");
        partner.add("Pepa");
        partner.add("Jorge");
        partner.add("Rubén");
        partner.add("Carlos");

        System.out.println("Lista de compañeros");
        for (String nombre : partner) {
            System.out.println("- " + nombre);
        }
    }
}
