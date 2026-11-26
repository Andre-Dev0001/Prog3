
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class exercicio4 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o caminho de origem: ");
        File origem = new File(scanner.nextLine());
        System.out.print("Digite o caminho de destino: ");
        File destino = new File(scanner.nextLine());

        try {
            if (origem.getCanonicalFile().equals(destino.getCanonicalFile()) ||
                    (destino.exists() && java.nio.file.Files.isSameFile(origem.toPath(), destino.toPath()))) {
                System.out.println("A origem e o destino não podem ser o mesmo arquivo.");
            } else {
                try (FileInputStream entrada = new FileInputStream(origem);
                     FileOutputStream saida = new FileOutputStream(destino)) {
                    byte[] buffer = new byte[4096];
                    int quantidade;
                    while ((quantidade = entrada.read(buffer)) != -1) {
                        saida.write(buffer, 0, quantidade);
                    }
                }
                System.out.println("Cópia concluída!");
            }
        } catch (IOException e) {
            System.out.println("Erro ao copiar o arquivo: " + e.getMessage());
        }
        scanner.close();
    }
}
