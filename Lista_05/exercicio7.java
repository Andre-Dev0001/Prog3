
import java.util.Scanner;

public class exercicio7 {

    static void validarIdade(int idade) throws IllegalArgumentException {
        if (idade < 0) {
            throw new IllegalArgumentException("A idade não pode ser negativa!");
        }
    }

    static void validarNota(double nota) throws IllegalArgumentException {
        if (!Double.isFinite(nota) || nota < 0 || nota > 10) {
            throw new IllegalArgumentException("A nota deve estar entre 0 e 10!");
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int aceitos = 0;
        int rejeitados = 0;
        String continuar = "s";

        while (continuar.equalsIgnoreCase("s")) {
            try {
                System.out.print("Digite o nome do aluno: ");
                String nome = scanner.nextLine();

                System.out.print("Digite a idade: ");
                String textoIdade = scanner.nextLine();

                System.out.print("Digite a nota: ");
                String textoNota = scanner.nextLine();

                int idade = Integer.parseInt(textoIdade);
                double nota = Double.parseDouble(textoNota.replace(',', '.'));

                validarIdade(idade);
                validarNota(nota);

                aceitos++;
                System.out.println("Cadastro aceito: " + nome);
            } catch (NumberFormatException e) {
                rejeitados++;
                System.out.println("Cadastro rejeitado! Idade ou nota inválida.");
            } catch (IllegalArgumentException e) {
                rejeitados++;
                System.out.println("Cadastro rejeitado! " + e.getMessage());
            } finally {
                System.out.println("Cadastro finalizado.");
            }

            System.out.print("Deseja cadastrar outro aluno? (s/n): ");
            continuar = scanner.nextLine();
        }

        System.out.println("Cadastros aceitos: " + aceitos);
        System.out.println("Cadastros rejeitados: " + rejeitados);
        scanner.close();
    }
}
