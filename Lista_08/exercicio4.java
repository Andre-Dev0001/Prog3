
import javax.swing.*;
import java.awt.*;

public class exercicio4 {

    static int contador = 0;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> criarJanela());
    }

    static void criarJanela() {

        JFrame janela = new JFrame("Contador");
        JLabel valor = new JLabel("0", SwingConstants.CENTER);
        JButton aumentar = new JButton("+1");
        JButton diminuir = new JButton("-1");
        JButton zerar = new JButton("Zerar");
        JPanel botoes = new JPanel(new FlowLayout());

        diminuir.setEnabled(false);
        aumentar.addActionListener(e -> {
            contador++;
            valor.setText(String.valueOf(contador));
            diminuir.setEnabled(true);
        });
        diminuir.addActionListener(e -> {
            contador--;
            valor.setText(String.valueOf(contador));
            diminuir.setEnabled(contador > 0);
        });
        zerar.addActionListener(e -> {
            contador = 0;
            valor.setText("0");
            diminuir.setEnabled(false);
        });

        botoes.add(aumentar);
        botoes.add(diminuir);
        botoes.add(zerar);
        janela.add(valor, BorderLayout.CENTER);
        janela.add(botoes, BorderLayout.SOUTH);
        janela.setSize(350, 180);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLocationRelativeTo(null);
        janela.setVisible(true);
    }
}
