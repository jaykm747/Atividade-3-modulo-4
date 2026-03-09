import java.util.ArrayList;
import java.util.HashSet;

public class Conversao {
    public static void main(String[] args) {

        ArrayList<String> palavras = new ArrayList<>();
        palavras.add("Teach");
        palavras.add("Curso");
        palavras.add("Programação");
        palavras.add("Estudo Java");
        palavras.add("Curso");

        System.out.println("ArrayList original: " + palavras);

        HashSet<String> conjunto = new HashSet<>(palavras);
        System.out.println("HashSet: " + conjunto);

        ArrayList<String> listaResultado = new ArrayList<>(conjunto);
        System.out.println("ArrayList nova: " + listaResultado);
    }
}
