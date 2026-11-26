
import javax.swing.*;
import java.awt.*;

public class exercicio1 {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> criarJanela());
    }

    static void criarJanela() {

        JFrame janela = new JFrame("Boas-vindas");
        JLabel texto = new JLabel("Bem-vindo ao programa!", SwingConstants.CENTER);
        JButton fechar = new JButton("Fechar");

        janela.setLayout(new BorderLayout());
        janela.add(texto, BorderLayout.CENTER);
        janela.add(fechar, BorderLayout.SOUTH);
        fechar.addActionListener(e -> janela.dispose());
        janela.setSize(350, 180);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLocationRelativeTo(null);
        janela.setVisible(true);
    }
}
