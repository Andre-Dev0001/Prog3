
import java.io.File;
import java.util.Scanner;

public class exercicio3 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o caminho: ");
        File arquivo = new File(scanner.nextLine());
        System.out.println("Caminho absoluto: " + arquivo.getAbsolutePath());

        if (!arquivo.exists()) {
            System.out.println("O recurso não existe.");
        } else if (arquivo.isFile()) {
            System.out.println("É um arquivo.");
            System.out.println("Tamanho: " + arquivo.length() + " bytes");
        } else if (arquivo.isDirectory()) {
            System.out.println("É um diretório.");
            File[] itens = arquivo.listFiles();
            if (itens == null) {
                System.out.println("Não foi possível listar o diretório.");
            } else {
                for (File item : itens) {
                    System.out.println(item.getName() + (item.isDirectory() ? " (Diretório)" : " (Arquivo)"));
                }
            }
        }
        scanner.close();
    }
}
