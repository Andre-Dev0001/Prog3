
import java.util.ArrayList;
import java.util.Scanner;

public class exercicio1 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<Integer> numeros = new ArrayList<>();
        int soma = 0;

        for (int i = 0; i < 10; i++) {
            System.out.print("Digite um número: ");
            numeros.add(scanner.nextInt());
        }

        for (int numero : numeros) {
            soma += numero;
        }

        System.out.println("Números: " + numeros);
        System.out.println("Soma: " + soma);
        System.out.println("Média: " + (double) soma / numeros.size());
        numeros.removeIf(numero -> numero % 2 == 0);
        System.out.println("Lista sem números pares: " + numeros);

        scanner.close();
    }
}
