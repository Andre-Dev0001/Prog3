
import javax.swing.*;
import java.awt.*;

public class exercicio3 {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> criarJanela());
    }

    static void criarJanela() {

        JFrame janela = new JFrame("Calculadora");
        JTextField numero1 = new JTextField();
        JTextField numero2 = new JTextField();
        JComboBox<String> operacao = new JComboBox<>(new String[]{"Somar", "Subtrair", "Multiplicar", "Dividir"});
        JCheckBox mostrar = new JCheckBox("Mostrar em JOptionPane");
        JButton calcular = new JButton("Calcular");
        JLabel resultado = new JLabel("Resultado: ");

        janela.setLayout(new GridLayout(5, 2, 8, 8));
        janela.add(new JLabel("Primeiro número:"));
        janela.add(numero1);
        janela.add(new JLabel("Segundo número:"));
        janela.add(numero2);
        janela.add(new JLabel("Operação:"));
        janela.add(operacao);
        janela.add(mostrar);
        janela.add(calcular);
        janela.add(resultado);

        calcular.addActionListener(e -> {
            try {
                double a = Double.parseDouble(numero1.getText().replace(',', '.'));
                double b = Double.parseDouble(numero2.getText().replace(',', '.'));
                double valor;

                if (!Double.isFinite(a) || !Double.isFinite(b)) {
                    throw new NumberFormatException();
                }

                switch (operacao.getSelectedIndex()) {
                    case 0: valor = a + b; break;
                    case 1: valor = a - b; break;
                    case 2: valor = a * b; break;
                    default:
                        if (b == 0) {
                            throw new ArithmeticException("Não é possível dividir por zero!");
                        }
                        valor = a / b;
                }

                resultado.setText("Resultado: " + valor);
                if (mostrar.isSelected()) {
                    JOptionPane.showMessageDialog(janela, resultado.getText());
                }
            } catch (NumberFormatException erro) {
                resultado.setText("Resultado: ");
                JOptionPane.showMessageDialog(janela, "Digite números válidos!");
            } catch (ArithmeticException erro) {
                resultado.setText("Resultado: ");
                JOptionPane.showMessageDialog(janela, erro.getMessage());
            }
        });
        janela.setSize(450, 240);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLocationRelativeTo(null);
        janela.setVisible(true);
    }
}
