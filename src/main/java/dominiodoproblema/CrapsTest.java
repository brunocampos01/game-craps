package dominiodoproblema;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class CrapsTest {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DisplayMesa janela = new DisplayMesa();
            janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            janela.setVisible(true);
        });
    }
}
