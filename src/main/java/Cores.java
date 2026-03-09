import java.util.HashSet;
public class Cores {
    public static void main(String[] args) {

        HashSet<String> cores = new HashSet<>();
        cores.add("Vermelho");
        cores.add("Azul");
        cores.add("Preto");
        cores.add("Amarelo");
        cores.add("verde");

        System.out.println("Tamanho do conjunto: " + cores.size());

        boolean adicionou = cores.add("Azul");
        System.out.println("Tentativa de adicionar 'Azul' novamente: " + adicionou);

        cores.remove("Amarelo");
        System.out.println("Conjunto após remover a cor Amarelo: " + cores);

        System.out.println("O conjunto contém a cor Rosa? " + cores.contains("Rosa"));

        System.out.println("Todas as cores do conjunto:");
        for (String cor : cores) {
            System.out.println(cor);
        }
    }
}
