package bilesenler;

import javax.swing.*;
import java.awt.*;

public class SuDeposuGorseli extends JPanel {
    private double doluluk = 40.0;
    private double sicaklik = 18.0;
    private String depoAdi = "Depo Seçilmedi";

    public SuDeposuGorseli() {
        setPreferredSize(new Dimension(210, 250));
        setOpaque(false);
    }

    public void guncelle(String depoAdi, double doluluk, double sicaklik) {
        this.depoAdi = depoAdi;
        this.doluluk = Math.max(0, Math.min(100, doluluk));
        this.sicaklik = sicaklik;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int genislik = getWidth();
        int tankX = (genislik - 120) / 2;
        int tankY = 38;
        int tankGenislik = 120;
        int tankYukseklik = 170;

        g2.setColor(Tema.METIN_KOYU);
        g2.setFont(Tema.KALIN_FONT);
        FontMetrics fm = g2.getFontMetrics();
        g2.drawString(depoAdi, Math.max(8, (genislik - fm.stringWidth(depoAdi)) / 2), 22);

        g2.setColor(new Color(238, 242, 246));
        g2.fillRoundRect(tankX, tankY, tankGenislik, tankYukseklik, 18, 18);

        int suYuksekligi = (int) Math.round((doluluk / 100.0) * (tankYukseklik - 6));
        int suY = tankY + tankYukseklik - suYuksekligi - 3;

        if (sicaklik <= 2.0) {
            g2.setColor(new Color(116, 185, 255));
        } else if (doluluk <= 25.0) {
            g2.setColor(Tema.KIRMIZI);
        } else if (doluluk <= 50.0) {
            g2.setColor(Tema.TURUNCU);
        } else {
            g2.setColor(Tema.MAVI);
        }

        if (suYuksekligi > 0) {
            g2.fillRoundRect(tankX + 3, suY, tankGenislik - 6, suYuksekligi, 14, 14);
        }

        g2.setColor(new Color(178, 190, 195));
        for (int oran : new int[]{25, 50, 75}) {
            int cizgiY = tankY + tankYukseklik - (int) ((oran / 100.0) * tankYukseklik);
            g2.drawLine(tankX + 8, cizgiY, tankX + 24, cizgiY);
        }

        g2.setStroke(new BasicStroke(2f));
        g2.setColor(Tema.METIN_KOYU);
        g2.drawRoundRect(tankX, tankY, tankGenislik, tankYukseklik, 18, 18);

        String yuzde = "%" + String.format("%.1f", doluluk);
        g2.setFont(new Font("SansSerif", Font.BOLD, 16));
        FontMetrics fmY = g2.getFontMetrics();
        g2.drawString(yuzde, tankX + (tankGenislik - fmY.stringWidth(yuzde)) / 2, tankY + (tankYukseklik / 2) + 6);

        String isi = "Sıcaklık: " + sicaklik + " °C" + (sicaklik <= 2.0 ? " (DONMA RİSKİ)" : "");
        g2.setFont(new Font("SansSerif", Font.BOLD, 11));
        FontMetrics fmI = g2.getFontMetrics();
        g2.setColor(sicaklik <= 2.0 ? Tema.KIRMIZI : Tema.METIN_KOYU);
        g2.drawString(isi, Math.max(8, (genislik - fmI.stringWidth(isi)) / 2), tankY + tankYukseklik + 20);
    }
}
