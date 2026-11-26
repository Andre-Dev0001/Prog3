
import javax.swing.*;
import java.awt.*;

public class exercicio2 {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> criarJanela());
    }

    static void criarJanela() {

        JFrame janela = new JFrame("Login");
        JTextField usuario = new JTextField(15);
        JPasswordField senha = new JPasswordField(15);
        JButton entrar = new JButton("Entrar");

        janela.setLayout(new GridLayout(3, 2, 8, 8));
        janela.add(new JLabel("Usuário:"));
        janela.add(usuario);
        janela.add(new JLabel("Senha:"));
        janela.add(senha);
        janela.add(new JLabel());
        janela.add(entrar);

        entrar.addActionListener(e -> JOptionPane.showMessageDialog(janela, "Bem-vindo, " + usuario.getText() + "!"));
        janela.setSize(350, 180);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLocationRelativeTo(null);
        janela.setVisible(true);
    }
}
