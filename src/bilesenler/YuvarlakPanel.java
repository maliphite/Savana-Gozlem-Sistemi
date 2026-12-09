package bilesenler;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class YuvarlakPanel extends JPanel {
    private final int yaricap;

    public YuvarlakPanel(int yaricap) {
        this.yaricap = yaricap;
        setOpaque(false);
        setBackground(Tema.KART_ARKA_PLAN);
        setBorder(new EmptyBorder(12, 12, 12, 12));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, yaricap, yaricap);
        g2.setColor(Tema.KENARLIK);
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, yaricap, yaricap);
        g2.dispose();
        super.paintComponent(g);
    }
}
