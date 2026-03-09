import java.util.ArrayList;
import java.util.HashSet;

public class Diferenca {
    public static void main(String[] args) {

        ArrayList<Integer> lista = new ArrayList<>();
        HashSet<Integer> conjunto = new HashSet<>();

        int[] numeros = {5, 3, 8, 1, 3, 5};
        for (int n : numeros) {
            lista.add(n);
            conjunto.add(n);
        }

        System.out.println("ArrayList: " + lista);

        System.out.println("HashSet: " + conjunto);

        System.out.println("\nObservação:");
        System.out.println("ArrayList mantém a ordem de inserção e permite duplicação");
        System.out.println("HashSet não segue ordem e não permite duplicação.");
    }
}
