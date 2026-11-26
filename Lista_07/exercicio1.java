
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.Scanner;

public class exercicio1 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o caminho do arquivo: ");
        String caminho = scanner.nextLine();

        try (FileInputStream arquivo = new FileInputStream(caminho);
             InputStreamReader leitor = new InputStreamReader(arquivo);
             BufferedReader buffer = new BufferedReader(leitor)) {
            String linha;
            while ((linha = buffer.readLine()) != null) {
                System.out.println(linha);
            }
        } catch (IOException e) {
            System.out.println("Não foi possível abrir ou ler o arquivo: " + e.getMessage());
        }
        scanner.close();
    }
}
