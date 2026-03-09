import java.util.ArrayList;
import java.util.HashSet;

public class Numeros {
    public static void main(String[] args) {

        ArrayList<Integer> numeros = new ArrayList<>();
        numeros.add(1);
        numeros.add(2);
        numeros.add(3);
        numeros.add(4);
        numeros.add(5);
        numeros.add(6);

        System.out.println("Lista original: " + numeros);

        numeros.removeIf(n -> n % 2 == 0);
        System.out.println("Lista após remover números pares: " + numeros);

        HashSet<Integer> conjuntoImpares = new HashSet<>(numeros);
        System.out.println("HashSet com números ímpares: " + conjuntoImpares);

        System.out.println(conjuntoImpares.contains(3));
    }
}
