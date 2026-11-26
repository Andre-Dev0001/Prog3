
import java.util.ArrayList;
import java.util.Scanner;

public class exercicio4 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<String> livros = new ArrayList<>();
        int opcao;

        do {
            System.out.println("\n1 - Adicionar livro\n2 - Listar livros\n3 - Pesquisar livro\n4 - Remover livro\n0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = Integer.parseInt(scanner.nextLine());

            switch (opcao) {
                case 1:
                    System.out.print("Digite o título: ");
                    livros.add(scanner.nextLine());
                    System.out.println("Livro adicionado!");
                    break;
                case 2:
                    for (int i = 0; i < livros.size(); i++) {
                        System.out.println(i + " - " + livros.get(i));
                    }
                    System.out.println("Total de livros: " + livros.size());
                    break;
                case 3:
                    System.out.print("Digite o título: ");
                    String titulo = scanner.nextLine();
                    System.out.println(livros.contains(titulo) ? "Livro encontrado!" : "Livro não encontrado!");
                    break;
                case 4:
                    System.out.print("Digite o índice: ");
                    int indice = Integer.parseInt(scanner.nextLine());
                    if (indice >= 0 && indice < livros.size()) {
                        livros.remove(indice);
                        System.out.println("Livro removido!");
                    } else {
                        System.out.println("Índice inválido!");
                    }
                    break;
                case 0:
                    System.out.println("Encerrando programa...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        scanner.close();
    }
}
