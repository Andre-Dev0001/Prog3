
import java.io.PrintStream;
import java.io.IOException;
import java.util.Scanner;

public class exercicio2 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o texto (FIM para encerrar):");
        try (PrintStream arquivo = new PrintStream("anotacoes.txt")) {
            while (scanner.hasNextLine()) {
                String linha = scanner.nextLine();
                if (linha.equals("FIM")) {
                    break;
                }
                arquivo.println(linha);
            }
            arquivo.close();
            if (arquivo.checkError()) {
                System.out.println("Ocorreu um erro na gravação.");
            } else {
                System.out.println("Gravação concluída!");
            }
        } catch (IOException e) {
            System.out.println("Erro ao criar o arquivo: " + e.getMessage());
        }
        scanner.close();
    }
}
