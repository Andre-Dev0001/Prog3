
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Scanner;

public class exercicio5 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o caminho do arquivo: ");
        String caminho = scanner.nextLine();
        int linhas = 0;
        int palavras = 0;
        int caracteres = 0;
        String maiorLinha = "";

        try (BufferedReader buffer = new BufferedReader(new InputStreamReader(new FileInputStream(caminho)))) {
            String linha;
            while ((linha = buffer.readLine()) != null) {
                linhas++;
                caracteres += linha.length();
                if (!linha.trim().isEmpty()) {
                    palavras += linha.trim().split("\\s+").length;
                }
                if (linha.length() > maiorLinha.length()) {
                    maiorLinha = linha;
                }
            }
            System.out.println("Linhas: " + linhas);
            System.out.println("Palavras: " + palavras);
            System.out.println("Caracteres: " + caracteres);
            System.out.println("Maior linha: " + (linhas == 0 ? "Arquivo vazio" : maiorLinha));
        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo: " + e.getMessage());
        }
        scanner.close();
    }
}
