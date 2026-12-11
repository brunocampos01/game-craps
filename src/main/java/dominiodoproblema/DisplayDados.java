package dominiodoproblema;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JPanel;
import javax.swing.Timer;
import javax.swing.border.MatteBorder;

public class DisplayDados extends JPanel implements ActionListener {
    private static final long serialVersionUID = 1L;
    private static final int DELAY_MS = 10;

    private final TratamentoDado dado1, dado2;
    private final Timer clock;
    private final Regra regras;
    private final DisplayMesa display;
    protected Mesa mesa;

    public DisplayDados(DisplayMesa displ, Mesa table) {
        setBackground(new Color(0, 153, 51));
        setBorder(new MatteBorder(10, 10, 10, 10, new Color(102, 102, 0)));
        display = displ;
        regras = new Regra();
        dado1 = new TratamentoDado();
        dado2 = new TratamentoDado();
        clock = new Timer(DELAY_MS, this);
        mesa = table;
    }

    // a cada tick do timer, anima os dados; quando param, avalia o lance
    public void actionPerformed(ActionEvent e) {
        if (diceAreRolling()) {
            if (dado1.isRolling()) {
                dado1.avoidCollision(dado2);
            } else if (dado2.isRolling()) {
                dado2.avoidCollision(dado1);
            }
        } else {
            clock.stop();
            int dadoA = dado1.getNumDots();
            int dadoB = dado2.getNumDots();
            int totalSomaDados = dadoA + dadoB;

            // o point eh compartilhado pela mesa (pode ter sido definido pelo adversario)
            regras.definirPoint(mesa.point);
            int result = regras.regraPrincipal(totalSomaDados);

            display.update(result, regras.getPoint(), totalSomaDados, dadoA, dadoB);
        }
        repaint();
    }

    // lancar dados ao click em lancarDadosButton
    public void rollDice() {
        TratamentoDado.setLimites(3, getWidth() - 3, 3, getHeight() - 3);
        dado1.roll();
        dado2.roll();
        clock.start();
    }

    // returns true se dados rolando
    public boolean diceAreRolling() {
        return dado1.isRolling() || dado2.isRolling();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        dado1.desenha(g);
        dado2.desenha(g);
    }
}
