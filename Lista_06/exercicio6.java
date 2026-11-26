
import java.util.HashMap;
import java.util.Scanner;

public class exercicio6 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        HashMap<String, Integer> estoque = new HashMap<>();
        int opcao;

        do {
            System.out.println("\n1 - Cadastrar\n2 - Consultar\n3 - Atualizar\n4 - Remover\n5 - Listar\n0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = Integer.parseInt(scanner.nextLine());
            String produto;
            int quantidade;

            switch (opcao) {
                case 1:
                    System.out.print("Digite o produto: ");
                    produto = scanner.nextLine();
                    if (estoque.containsKey(produto)) {
                        System.out.println("Produto já cadastrado!");
                    } else {
                        System.out.print("Digite a quantidade: ");
                        quantidade = Integer.parseInt(scanner.nextLine());
                        if (quantidade >= 0) {
                            estoque.put(produto, quantidade);
                            System.out.println("Produto cadastrado!");
                        } else {
                            System.out.println("Quantidade inválida!");
                        }
                    }
                    break;
                case 2:
                    System.out.print("Digite o produto: ");
                    produto = scanner.nextLine();
                    if (estoque.containsKey(produto)) {
                        System.out.println("Quantidade: " + estoque.get(produto));
                    } else {
                        System.out.println("Produto inexistente!");
                    }
                    break;
                case 3:
                    System.out.print("Digite o produto: ");
                    produto = scanner.nextLine();
                    if (estoque.containsKey(produto)) {
                        System.out.print("Digite a nova quantidade: ");
                        quantidade = Integer.parseInt(scanner.nextLine());
                        if (quantidade >= 0) {
                            estoque.put(produto, quantidade);
                            System.out.println("Estoque atualizado!");
                        } else {
                            System.out.println("Quantidade inválida!");
                        }
                    } else {
                        System.out.println("Produto inexistente!");
                    }
                    break;
                case 4:
                    System.out.print("Digite o produto: ");
                    produto = scanner.nextLine();
                    if (estoque.remove(produto) != null) {
                        System.out.println("Produto removido!");
                    } else {
                        System.out.println("Produto inexistente!");
                    }
                    break;
                case 5:
                    for (String nome : estoque.keySet()) {
                        System.out.println(nome + ": " + estoque.get(nome));
                    }
                    System.out.println("Total de produtos: " + estoque.size());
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
