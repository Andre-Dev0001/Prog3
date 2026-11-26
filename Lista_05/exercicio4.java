
import java.util.Scanner;

public class exercicio4 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String[] nomes = {"Joao", "Maria", "Pedro", "Ana", "Lucas"};

        System.out.print("Digite um índice de 0 a 4: ");
        int indice = scanner.nextInt();

        try {
            System.out.println("Nome: " + nomes[indice]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Índice inválido! Escolha uma posição de 0 a 4.");
        }

        scanner.close();
    }
}
