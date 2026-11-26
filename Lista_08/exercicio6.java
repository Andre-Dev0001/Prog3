
import javax.swing.*;
import java.awt.*;

public class exercicio6 {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> criarJanela());
    }

    static void criarJanela() {

        JFrame janela = new JFrame("Preferências de texto");
        JLabel texto = new JLabel("Exemplo de texto", SwingConstants.CENTER);
        JCheckBox negrito = new JCheckBox("Negrito");
        JCheckBox italico = new JCheckBox("Itálico");
        JRadioButton pequeno = new JRadioButton("Pequeno");
        JRadioButton medio = new JRadioButton("Médio", true);
        JRadioButton grande = new JRadioButton("Grande");
        ButtonGroup grupo = new ButtonGroup();
        JPanel controles = new JPanel(new FlowLayout());

        grupo.add(pequeno);
        grupo.add(medio);
        grupo.add(grande);
        controles.add(negrito);
        controles.add(italico);
        controles.add(pequeno);
        controles.add(medio);
        controles.add(grande);

        Runnable atualizar = () -> {
            int estilo = Font.PLAIN;
            if (negrito.isSelected()) {
                estilo |= Font.BOLD;
            }
            if (italico.isSelected()) {
                estilo |= Font.ITALIC;
            }
            int tamanho = pequeno.isSelected() ? 12 : grande.isSelected() ? 24 : 18;
            texto.setFont(new Font("SansSerif", estilo, tamanho));
        };

        negrito.addActionListener(e -> atualizar.run());
        italico.addActionListener(e -> atualizar.run());
        pequeno.addActionListener(e -> atualizar.run());
        medio.addActionListener(e -> atualizar.run());
        grande.addActionListener(e -> atualizar.run());
        atualizar.run();

        janela.add(texto, BorderLayout.CENTER);
        janela.add(controles, BorderLayout.SOUTH);
        janela.setSize(480, 200);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLocationRelativeTo(null);
        janela.setVisible(true);
    }
}
