
import java.util.HashSet;
import java.util.Scanner;

public class exercicio5 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        HashSet<String> participantes = new HashSet<>();

        while (true) {
            System.out.print("Digite o nome ou fim: ");
            String nome = scanner.nextLine();
            if (nome.equals("fim")) {
                break;
            }
            if (participantes.add(nome)) {
                System.out.println("Participante registrado!");
            } else {
                System.out.println("Participante já registrado!");
            }
        }

        System.out.println("Participantes:");
        for (String nome : participantes) {
            System.out.println(nome);
        }
        System.out.println("Quantidade: " + participantes.size());
        System.out.print("Digite o nome para consultar: ");
        String nome = scanner.nextLine();
        System.out.println(participantes.contains(nome) ? "Participante inscrito!" : "Participante não inscrito!");

        scanner.close();
    }
}
