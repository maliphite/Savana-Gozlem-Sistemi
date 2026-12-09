package bilesenler;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ModernButon extends JButton {
    private final Color normalRenk;
    private final Color hoverRenk;

    public ModernButon(String metin, Color renk) {
        super(metin);
        this.normalRenk = renk;
        this.hoverRenk = renk.darker();
        setFont(Tema.KALIN_FONT);
        setForeground(Color.WHITE);
        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (isEnabled()) {
                    setBackground(hoverRenk);
                }
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                setBackground(normalRenk);
                repaint();
            }
        });
        setBackground(normalRenk);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(isEnabled() ? getBackground() : Color.LIGHT_GRAY);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
        g2.dispose();
        super.paintComponent(g);
    }
}
