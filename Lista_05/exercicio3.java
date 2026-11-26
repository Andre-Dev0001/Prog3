
import java.util.Scanner;

public class exercicio3 {

    static double calcularRaiz(int numero) throws IllegalArgumentException {
        if (numero < 0) {
            throw new IllegalArgumentException("Não é possível calcular a raiz de um número negativo!");
        }

        return Math.sqrt(numero);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número inteiro: ");
        int numero = scanner.nextInt();

        try {
            System.out.println("Raiz quadrada: " + calcularRaiz(numero));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        scanner.close();
    }
}
