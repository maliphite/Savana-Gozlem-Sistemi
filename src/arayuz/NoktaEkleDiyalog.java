package arayuz;

import bilesenler.ModernButon;
import bilesenler.Tema;
import model.GozlemIstasyonu;
import model.SavanaNoktasi;
import model.SulakAlanNoktasi;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class NoktaEkleDiyalog extends JDialog {
    private SavanaNoktasi olusturulanNokta = null;

    public NoktaEkleDiyalog(JFrame ebeveyn) {
        super(ebeveyn, "Yeni Savana Noktası Ekle", true);
        setSize(370, 270);
        setLocationRelativeTo(ebeveyn);
        setLayout(new GridLayout(0, 2, 8, 8));
        ((JComponent) getContentPane()).setBorder(new EmptyBorder(14, 14, 14, 14));
        getContentPane().setBackground(Tema.ARKA_PLAN);

        JTextField txtId = new JTextField("SV-04");
        JTextField txtBolge = new JTextField("Batı Kurak Bölge");
        JComboBox<String> cmbTip = new JComboBox<>(new String[]{"Sulak Alan Noktası", "Gözlem İstasyonu"});
        JTextField txtDoluluk = new JTextField("55");
        JTextField txtSicaklik = new JTextField("22");

        ModernButon btnKaydet = new ModernButon("Kaydet", Tema.ANA_YESIL);
        ModernButon btnIptal = new ModernButon("İptal", Tema.KIRMIZI);

        add(new JLabel("Nokta Kodu (ID):"));
        add(txtId);
        add(new JLabel("Bölge Adı:"));
        add(txtBolge);
        add(new JLabel("Nokta Türü:"));
        add(cmbTip);
        add(new JLabel("Su Doluluk (%):"));
        add(txtDoluluk);
        add(new JLabel("Sıcaklık (°C):"));
        add(txtSicaklik);
        add(btnKaydet);
        add(btnIptal);

        btnIptal.addActionListener(e -> dispose());

        btnKaydet.addActionListener(e -> {
            String id = txtId.getText().trim();
            String bolge = txtBolge.getText().trim();
            if (id.isEmpty() || bolge.isEmpty()) {
                JOptionPane.showMessageDialog(this, "ID ve bölge adı boş bırakılamaz.", "Uyarı", JOptionPane.WARNING_MESSAGE);
                return;
            }
            try {
                double doluluk = Double.parseDouble(txtDoluluk.getText().trim());
                double sicaklik = Double.parseDouble(txtSicaklik.getText().trim());
                if ("Gözlem İstasyonu".equals(cmbTip.getSelectedItem())) {
                    olusturulanNokta = new GozlemIstasyonu(id, bolge, doluluk, sicaklik);
                } else {
                    olusturulanNokta = new SulakAlanNoktasi(id, bolge, doluluk, sicaklik);
                }
                dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Geçerli sayısal değerler girin.", "Hata", JOptionPane.ERROR_MESSAGE);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Sınır Hatası", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    public SavanaNoktasi getOlusturulanNokta() {
        return olusturulanNokta;
    }
}
