
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.io.PrintStream;
import java.io.IOException;
import java.util.Scanner;

public class exercicio7 {

    static File arquivo = new File("alunos.txt");

    static void cadastrarAluno(Scanner scanner) {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Curso: ");
        String curso = scanner.nextLine();
        System.out.print("Nota: ");
        try {
            double nota = Double.parseDouble(scanner.nextLine().replace(',', '.'));
            if (!Double.isFinite(nota) || nota < 0 || nota > 10 || nome.contains(";") || curso.contains(";")) {
                System.out.println("Dados inválidos.");
                return;
            }
            try (PrintStream saida = new PrintStream(new FileOutputStream(arquivo, true))) {
                saida.println(nome + ";" + curso + ";" + nota);
                saida.close();
                System.out.println(saida.checkError() ? "Erro na gravação." : "Aluno cadastrado!");
            }
        } catch (NumberFormatException e) {
            System.out.println("Nota inválida.");
        } catch (IOException e) {
            System.out.println("Erro ao gravar: " + e.getMessage());
        }
    }

    static boolean verificarArquivo() {
        if (!arquivo.exists()) {
            System.out.println("O arquivo não existe.");
            return false;
        }
        if (arquivo.length() == 0) {
            System.out.println("O arquivo está vazio.");
            return false;
        }
        return true;
    }

    static void listarAlunos() {
        if (!verificarArquivo()) {
            return;
        }
        try (BufferedReader leitor = new BufferedReader(new InputStreamReader(new FileInputStream(arquivo)))) {
            String linha;
            while ((linha = leitor.readLine()) != null) {
                String[] dados = linha.split(";", -1);
                if (dados.length == 3) {
                    System.out.println("Nome: " + dados[0] + " | Curso: " + dados[1] + " | Nota: " + dados[2]);
                } else {
                    System.out.println("Registro inválido.");
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler: " + e.getMessage());
        }
    }

    static void calcularMedia() {
        if (!verificarArquivo()) {
            return;
        }
        double soma = 0;
        int quantidade = 0;
        try (BufferedReader leitor = new BufferedReader(new InputStreamReader(new FileInputStream(arquivo)))) {
            String linha;
            while ((linha = leitor.readLine()) != null) {
                String[] dados = linha.split(";", -1);
                if (dados.length == 3) {
                    try {
                        double nota = Double.parseDouble(dados[2]);
                        if (Double.isFinite(nota) && nota >= 0 && nota <= 10) {
                            soma += nota;
                            quantidade++;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Registro com nota inválida.");
                    }
                }
            }
            if (quantidade > 0) {
                System.out.printf("Média das notas: %.2f%n", soma / quantidade);
            } else {
                System.out.println("Nenhuma nota válida cadastrada.");
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String opcao;
        do {
            System.out.println("\n1 - Cadastrar aluno");
            System.out.println("2 - Listar alunos");
            System.out.println("3 - Calcular média");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = scanner.nextLine();
            switch (opcao) {
                case "1": cadastrarAluno(scanner); break;
                case "2": listarAlunos(); break;
                case "3": calcularMedia(); break;
                case "0": break;
                default: System.out.println("Opção inválida.");
            }
        } while (!opcao.equals("0"));
        scanner.close();
    }
}
