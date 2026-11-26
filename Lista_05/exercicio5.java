
import java.util.Scanner;

public class exercicio5 {

    static void validarIdade(int idade) throws IllegalArgumentException {
        if (idade < 0) {
            throw new IllegalArgumentException("A idade não pode ser negativa!");
        }
    }

    static void verificarIdade(int idade) throws IllegalArgumentException {
        validarIdade(idade);
        System.out.println("Idade válida: " + idade);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a idade: ");
        int idade = scanner.nextInt();

        try {
            verificarIdade(idade);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        scanner.close();
    }
}
