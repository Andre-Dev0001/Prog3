
import java.util.HashMap;
import java.util.Scanner;

public class exercicio3 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        HashMap<String, Integer> pessoas = new HashMap<>();

        while (pessoas.size() < 5) {
            System.out.print("Digite o nome: ");
            String nome = scanner.nextLine();
            System.out.print("Digite a idade: ");
            int idade = Integer.parseInt(scanner.nextLine());
            pessoas.put(nome, idade);
        }

        System.out.print("Digite o nome para consultar: ");
        String nome = scanner.nextLine();
        if (pessoas.containsKey(nome)) {
            System.out.println("Idade: " + pessoas.get(nome));
        } else {
            System.out.println("Pessoa não cadastrada!");
        }

        System.out.print("Digite o nome para remover: ");
        nome = scanner.nextLine();
        if (pessoas.containsKey(nome)) {
            pessoas.remove(nome);
            System.out.println("Pessoa removida!");
        } else {
            System.out.println("Pessoa não cadastrada!");
        }
        System.out.println("Cadastro atualizado: " + pessoas);

        scanner.close();
    }
}
