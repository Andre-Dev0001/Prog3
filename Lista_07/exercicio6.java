
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class exercicio6 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o caminho do diretório: ");
        File diretorio = new File(scanner.nextLine());
        int opcao;

        do {
            System.out.println("\n1 - Verificar diretório");
            System.out.println("2 - Criar diretório");
            System.out.println("3 - Listar arquivos e subdiretórios");
            System.out.println("4 - Exibir caminho e tamanho dos arquivos");
            System.out.println("5 - Criar arquivo de texto");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            if (opcao == 1) {
                System.out.println(diretorio.isDirectory() ? "O diretório existe." : "O caminho não é um diretório existente.");
            } else if (opcao == 2) {
                if (diretorio.isDirectory()) {
                    System.out.println("O diretório já existe.");
                } else if (diretorio.mkdirs()) {
                    System.out.println("Diretório criado!");
                } else {
                    System.out.println("Não foi possível criar o diretório.");
                }
            } else if (opcao >= 3 && opcao <= 5) {
                if (!diretorio.isDirectory()) {
                    System.out.println("Diretório inválido.");
                } else if (opcao == 3 || opcao == 4) {
                    File[] itens = diretorio.listFiles();
                    if (itens == null) {
                        System.out.println("Não foi possível listar o diretório.");
                    } else if (itens.length == 0) {
                        System.out.println("Diretório vazio.");
                    } else {
                        for (File item : itens) {
                            if (opcao == 3) {
                                System.out.println(item.getName() + (item.isDirectory() ? " (Diretório)" : " (Arquivo)"));
                            } else if (item.isFile()) {
                                System.out.println(item.getAbsolutePath() + " - " + item.length() + " bytes");
                            }
                        }
                    }
                } else {
                    System.out.print("Digite o nome do arquivo: ");
                    String nome = scanner.nextLine();
                    if (!nome.endsWith(".txt")) {
                        nome += ".txt";
                    }
                    try {
                        File arquivo = new File(diretorio, nome);
                        if (!arquivo.getCanonicalFile().getParentFile().equals(diretorio.getCanonicalFile())) {
                            System.out.println("Nome inválido.");
                        } else if (arquivo.createNewFile()) {
                            System.out.println("Arquivo criado!");
                        } else {
                            System.out.println("O arquivo já existe.");
                        }
                    } catch (IOException e) {
                        System.out.println("Erro ao criar arquivo: " + e.getMessage());
                    }
                }
            } else if (opcao != 0) {
                System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
        scanner.close();
    }
}
