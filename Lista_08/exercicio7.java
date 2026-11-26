
import javax.swing.*;
import java.awt.*;

public class exercicio7 {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> criarJanela());
    }

    static void criarJanela() {

        JFrame janela = new JFrame("Menu de aplicação");
        JMenuBar barra = new JMenuBar();
        JMenu arquivo = new JMenu("Arquivo");
        JMenu abrir = new JMenu("Abrir");
        JMenu ajuda = new JMenu("Ajuda");
        JMenuItem novo = new JMenuItem("Novo");
        JMenuItem texto = new JMenuItem("Texto");
        JMenuItem imagem = new JMenuItem("Imagem");
        JMenuItem sair = new JMenuItem("Sair");
        JMenuItem sobre = new JMenuItem("Sobre");
        JTextField escolhido = new JTextField();
        escolhido.setEditable(false);

        abrir.add(texto);
        abrir.add(imagem);
        arquivo.add(novo);
        arquivo.add(abrir);
        arquivo.add(sair);
        ajuda.add(sobre);
        barra.add(arquivo);
        barra.add(ajuda);
        janela.setJMenuBar(barra);
        janela.add(escolhido, BorderLayout.NORTH);

        novo.addActionListener(e -> escolhido.setText("Novo"));
        texto.addActionListener(e -> escolhido.setText("Abrir - Texto"));
        imagem.addActionListener(e -> escolhido.setText("Abrir - Imagem"));
        sobre.addActionListener(e -> escolhido.setText("Sobre"));
        sair.addActionListener(e -> {
            escolhido.setText("Sair");
            int resposta = JOptionPane.showConfirmDialog(janela, "Deseja sair?", "Confirmação", JOptionPane.YES_NO_OPTION);
            if (resposta == JOptionPane.YES_OPTION) {
                janela.dispose();
            }
        });
        janela.setSize(400, 220);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLocationRelativeTo(null);
        janela.setVisible(true);
    }
}
