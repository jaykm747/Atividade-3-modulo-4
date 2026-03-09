import java.util.ArrayList;

public class Frutas {
    public static void main(String[] args) {

        ArrayList<String> frutas = new ArrayList<>();
        frutas.add("Ameixa");
        frutas.add("Banana");
        frutas.add("Mamão");
        frutas.add("Goiaba");
        frutas.add("Manga");

        System.out.println("Tamanho da lista: " + frutas.size());

        System.out.println("Terceira fruta é: " + frutas.get(2));

        frutas.remove(0);
        System.out.println("Lista sem a primeira fruta: " + frutas);

        String frutaProcurada = "Manga";
        System.out.println(frutas.contains(frutaProcurada));

        System.out.println("Todas as frutas da lista:");
        for (String fruta : frutas) {
            System.out.println(fruta);
        }
    }
}

