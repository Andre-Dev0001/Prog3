
import javax.swing.*;
import java.awt.*;

public class exercicio5 {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> criarJanela());
    }

    static void criarJanela() {

        JFrame janela = new JFrame("Cadastro");
        JTextField nome = new JTextField();
        JTextField email = new JTextField();
        JTextField telefone = new JTextField();
        JButton salvar = new JButton("Salvar");
        JButton limpar = new JButton("Limpar");
        JPanel campos = new JPanel(new GridLayout(3, 2, 8, 8));
        JPanel botoes = new JPanel(new FlowLayout());

        campos.add(new JLabel("Nome:"));
        campos.add(nome);
        campos.add(new JLabel("E-mail:"));
        campos.add(email);
        campos.add(new JLabel("Telefone:"));
        campos.add(telefone);
        botoes.add(salvar);
        botoes.add(limpar);

        salvar.addActionListener(e -> JOptionPane.showMessageDialog(janela,
                "Nome: " + nome.getText() + "\nE-mail: " + email.getText() + "\nTelefone: " + telefone.getText()));
        limpar.addActionListener(e -> {
            nome.setText("");
            email.setText("");
            telefone.setText("");
        });

        janela.add(campos, BorderLayout.CENTER);
        janela.add(botoes, BorderLayout.SOUTH);
        janela.setSize(400, 220);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLocationRelativeTo(null);
        janela.setVisible(true);
    }
}
