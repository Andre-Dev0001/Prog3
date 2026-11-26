
import java.util.HashSet;
import java.util.Scanner;

public class exercicio2 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        HashSet<String> palavras = new HashSet<>();

        while (true) {
            System.out.print("Digite uma palavra ou fim: ");
            String palavra = scanner.nextLine();
            if (palavra.equals("fim")) {
                break;
            }
            palavras.add(palavra);
        }

        System.out.println("Palavras únicas:");
        for (String palavra : palavras) {
            System.out.println(palavra);
        }
        System.out.println("Java foi digitada? " + (palavras.contains("Java") ? "Sim" : "Não"));
        System.out.println("Quantidade: " + palavras.size());

        scanner.close();
    }
}
