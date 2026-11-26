
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class exercicio7 {

    static double calcularMedia(List<Double> notas) {
        double soma = 0;
        for (double nota : notas) {
            soma += nota;
        }
        return soma / notas.size();
    }

    static void listarAlunos(Map<String, List<Double>> alunos) {
        for (String nome : alunos.keySet()) {
            System.out.println(nome + " - Média: " + calcularMedia(alunos.get(nome)));
        }
        System.out.println("Total de alunos: " + alunos.size());
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Map<String, List<Double>> alunos = new HashMap<>();
        int opcao;

        do {
            System.out.println("\n1 - Cadastrar notas\n2 - Listar médias\n3 - Consultar aluno\n4 - Remover aluno\n0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = Integer.parseInt(scanner.nextLine());
            String nome;

            switch (opcao) {
                case 1:
                    System.out.print("Digite o nome do aluno: ");
                    nome = scanner.nextLine();
                    System.out.print("Quantidade de notas: ");
                    int quantidade = Integer.parseInt(scanner.nextLine());
                    if (quantidade <= 0) {
                        System.out.println("Quantidade inválida!");
                        break;
                    }
                    if (!alunos.containsKey(nome)) {
                        alunos.put(nome, new ArrayList<Double>());
                    }
                    for (int i = 0; i < quantidade; i++) {
                        System.out.print("Digite a nota: ");
                        double nota = Double.parseDouble(scanner.nextLine().replace(',', '.'));
                        if (nota >= 0 && nota <= 10) {
                            alunos.get(nome).add(nota);
                        } else {
                            System.out.println("Nota inválida!");
                            i--;
                        }
                    }
                    System.out.println("Notas cadastradas!");
                    System.out.println("Média: " + calcularMedia(alunos.get(nome)));
                    break;
                case 2:
                    listarAlunos(alunos);
                    break;
                case 3:
                    System.out.print("Digite o nome do aluno: ");
                    nome = scanner.nextLine();
                    if (alunos.containsKey(nome)) {
                        System.out.println("Notas: " + alunos.get(nome));
                        System.out.println("Média: " + calcularMedia(alunos.get(nome)));
                    } else {
                        System.out.println("Aluno não encontrado!");
                    }
                    break;
                case 4:
                    System.out.print("Digite o nome do aluno: ");
                    nome = scanner.nextLine();
                    if (alunos.remove(nome) != null) {
                        System.out.println("Aluno removido!");
                    } else {
                        System.out.println("Aluno não encontrado!");
                    }
                    listarAlunos(alunos);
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
