
import java.util.Scanner;

public class exercicio6 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Digite a descrição do produto: ");
            String descricao = scanner.nextLine();

            System.out.print("Digite o preço: R$ ");
            double preco = Double.parseDouble(scanner.nextLine().replace(',', '.'));

            System.out.print("Digite a quantidade: ");
            int quantidade = Integer.parseInt(scanner.nextLine());

            if (!Double.isFinite(preco) || preco < 0 || quantidade < 0) {
                throw new IllegalArgumentException("Preço ou quantidade inválidos!");
            }

            double total = preco * quantidade;
            System.out.println("Produto: " + descricao);
            System.out.printf("Valor total do estoque: R$ %.2f%n", total);
        } catch (NumberFormatException e) {
            System.out.println("Digite valores numéricos válidos!");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Encerrando programa...");
            scanner.close();
        }
    }
}
