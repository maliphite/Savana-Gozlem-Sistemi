package arayuz;

import bilesenler.*;
import model.*;
import servis.SavanaYoneticisi;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.Random;

public class AnaPencere extends JFrame {
    private final SavanaYoneticisi yonetici = new SavanaYoneticisi();
    private final DefaultListModel<String> logModel = new DefaultListModel<>();
    private final Random random = new Random();

    private final JComboBox<SavanaNoktasi> cmbNoktalar = new JComboBox<>();
    private final JTextField txtDoluluk = new JTextField("40", 8);
    private final JTextField txtSicaklik = new JTextField("18", 8);
    private final JCheckBox chkIsitici = new JCheckBox("Isıtıcı Aktif");
    private final JCheckBox chkKamera = new JCheckBox("Termal Kamera");
    private final JRadioButton rdbNormal = new JRadioButton("Normal Mod", true);
    private final JRadioButton rdbTasarruf = new JRadioButton("Tasarruf Modu");
    private final JRadioButton rdbAcil = new JRadioButton("Acil Koruma");
    private final JLabel lblDurum = new JLabel("DURUM: BEKLEMEDE", SwingConstants.CENTER);
    private final ModernButon btnEkipYonlendir = new ModernButon("Ekip Yönlendir", Tema.TURUNCU);
    private final SuDeposuGorseli depoGorseli = new SuDeposuGorseli();

    public AnaPencere() {
        setTitle("Savana - Akıllı Doğal Yaşam & Su Noktası Yönetim Paneli");
        setSize(1040, 560);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        for (SavanaNoktasi n : yonetici.getNoktalar()) {
            cmbNoktalar.addItem(n);
        }

        arayuzuKur();
        seciliNoktayiFormaYukle();
    }

    private void arayuzuKur() {
        JPanel anaPanel = new JPanel(new BorderLayout(12, 12));
        anaPanel.setBackground(Tema.ARKA_PLAN);
        anaPanel.setBorder(new EmptyBorder(12, 12, 12, 12));
        setContentPane(anaPanel);

        ButtonGroup modGrubu = new ButtonGroup();
        modGrubu.add(rdbNormal);
        modGrubu.add(rdbTasarruf);
        modGrubu.add(rdbAcil);

        YuvarlakPanel solKart = new YuvarlakPanel(18);
        solKart.setLayout(new GridLayout(0, 1, 5, 5));
        solKart.setPreferredSize(new Dimension(255, 0));

        ModernButon btnYeniNokta = new ModernButon("+ Yeni Nokta Ekle", Tema.MAVI);
        solKart.add(new JLabel("Savana Noktası:"));
        solKart.add(cmbNoktalar);
        solKart.add(btnYeniNokta);
        solKart.add(new JLabel("Su Doluluk (%0 - %100):"));
        solKart.add(txtDoluluk);
        solKart.add(new JLabel("Su Sıcaklığı (°C):"));
        solKart.add(txtSicaklik);
        solKart.add(chkIsitici);
        solKart.add(chkKamera);
        solKart.add(rdbNormal);
        solKart.add(rdbTasarruf);
        solKart.add(rdbAcil);

        ModernButon btnSensorVerisi = new ModernButon("Sensörden Veri Çek", Tema.MAVI);
        ModernButon btnSorgula = new ModernButon("Durum Sorgula", Tema.ANA_YESIL);
        ModernButon btnTumunuTara = new ModernButon("Tüm Noktaları Tara", Tema.KOYU_YESIL);
        btnEkipYonlendir.setEnabled(false);

        JPanel butonGrid = new JPanel(new GridLayout(2, 2, 8, 8));
        butonGrid.setOpaque(false);
        butonGrid.add(btnSensorVerisi);
        butonGrid.add(btnSorgula);
        butonGrid.add(btnTumunuTara);
        butonGrid.add(btnEkipYonlendir);

        lblDurum.setOpaque(true);
        lblDurum.setBackground(new Color(223, 230, 233));
        lblDurum.setForeground(Tema.METIN_KOYU);
        lblDurum.setFont(Tema.KALIN_FONT);
        lblDurum.setBorder(new EmptyBorder(10, 10, 10, 10));

        YuvarlakPanel ortaKart = new YuvarlakPanel(18);
        ortaKart.setLayout(new BorderLayout(10, 10));
        ortaKart.add(lblDurum, BorderLayout.NORTH);
        ortaKart.add(depoGorseli, BorderLayout.CENTER);
        ortaKart.add(butonGrid, BorderLayout.SOUTH);

        JList<String> lstLog = new JList<>(logModel);
        lstLog.setFont(new Font("SansSerif", Font.PLAIN, 11));
        ModernButon btnLogTemizle = new ModernButon("Logları Temizle", Tema.KIRMIZI);

        YuvarlakPanel sagKart = new YuvarlakPanel(18);
        sagKart.setLayout(new BorderLayout(8, 8));
        sagKart.setPreferredSize(new Dimension(310, 0));
        sagKart.add(new JLabel("Sistem Log Kayıtları"), BorderLayout.NORTH);
        sagKart.add(new JScrollPane(lstLog), BorderLayout.CENTER);
        sagKart.add(btnLogTemizle, BorderLayout.SOUTH);

        anaPanel.add(solKart, BorderLayout.WEST);
        anaPanel.add(ortaKart, BorderLayout.CENTER);
        anaPanel.add(sagKart, BorderLayout.EAST);

        btnYeniNokta.addActionListener(e -> {
            NoktaEkleDiyalog diyalog = new NoktaEkleDiyalog(this);
            diyalog.setVisible(true);
            SavanaNoktasi yeni = diyalog.getOlusturulanNokta();
            if (yeni != null) {
                yonetici.noktaEkle(yeni);
                cmbNoktalar.addItem(yeni);
                cmbNoktalar.setSelectedItem(yeni);
                logModel.add(0, new SavanaLog(yeni.toString(), "Yeni nokta kaydedildi.").toString());
            }
        });

        cmbNoktalar.addActionListener(e -> seciliNoktayiFormaYukle());
        btnSensorVerisi.addActionListener(e -> sensorVerisiSimuleEt());
        btnSorgula.addActionListener(e -> seciliNoktayiAnalizEt());
        btnTumunuTara.addActionListener(e -> tumNoktalariTara());
        btnEkipYonlendir.addActionListener(e -> ekipYonlendir());
        btnLogTemizle.addActionListener(e -> {
            logModel.clear();
            logModel.add(0, new SavanaLog("SİSTEM", "Log kayıtları temizlendi.").toString());
        });
    }

    private void seciliNoktayiFormaYukle() {
        SavanaNoktasi secili = (SavanaNoktasi) cmbNoktalar.getSelectedItem();
        if (secili != null) {
            txtDoluluk.setText(String.valueOf(secili.getSuDoluluk()));
            txtSicaklik.setText(String.valueOf(secili.getSicaklik()));
            chkIsitici.setSelected(secili.isIsiticiAktif());
            depoGorseli.guncelle(secili.getBolgeAdi(), secili.getSuDoluluk(), secili.getSicaklik());
        }
    }

    private void sensorVerisiSimuleEt() {
        double doluluk = Math.round((random.nextDouble() * 100.0) * 10.0) / 10.0;
        double sicaklik = Math.round((-5.0 + random.nextDouble() * 50.0) * 10.0) / 10.0;
        txtDoluluk.setText(String.valueOf(doluluk));
        txtSicaklik.setText(String.valueOf(sicaklik));
        SavanaNoktasi secili = (SavanaNoktasi) cmbNoktalar.getSelectedItem();
        if (secili != null) {
            depoGorseli.guncelle(secili.getBolgeAdi(), doluluk, sicaklik);
            logModel.add(0, new SavanaLog(secili.toString(), "Sensör simülasyonu -> %" + doluluk + ", " + sicaklik + "°C").toString());
        }
    }

    private String seciliModuAl() {
        if (rdbTasarruf.isSelected()) {
            return "TASARRUF";
        }
        if (rdbAcil.isSelected()) {
            return "ACİL";
        }
        return "NORMAL";
    }

    private void seciliNoktayiAnalizEt() {
        SavanaNoktasi secili = (SavanaNoktasi) cmbNoktalar.getSelectedItem();
        if (secili == null) {
            return;
        }
        try {
            double doluluk = Double.parseDouble(txtDoluluk.getText().trim());
            double sicaklik = Double.parseDouble(txtSicaklik.getText().trim());
            secili.setSuDoluluk(doluluk);
            secili.setSicaklik(sicaklik);
            secili.setIsiticiAktif(chkIsitici.isSelected());

            String sonuc = secili.durumAnaliziYap(seciliModuAl());
            chkIsitici.setSelected(secili.isIsiticiAktif());
            depoGorseli.guncelle(secili.getBolgeAdi(), doluluk, sicaklik);
            yonetici.dosyayaKaydet();

            lblDurum.setText("<html><center>" + sonuc + "</center></html>");
            lblDurum.setBackground(secili.isAlarmAktif() ? Tema.KIRMIZI : Tema.ANA_YESIL);
            lblDurum.setForeground(Color.WHITE);
            btnEkipYonlendir.setEnabled(secili.isAlarmAktif());

            logModel.add(0, new SavanaLog(secili.toString(), sonuc).toString());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Geçerli sayı girin.", "Hata", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Sınır Hatası", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void tumNoktalariTara() {
        for (SavanaNoktasi n : yonetici.getNoktalar()) {
            String sonuc = n.durumAnaliziYap(seciliModuAl());
            logModel.add(0, new SavanaLog(n.toString(), "[TOPLU] " + sonuc).toString());
        }
        lblDurum.setBackground(Tema.MAVI);
        lblDurum.setForeground(Color.WHITE);
        lblDurum.setText("TÜM NOKTALAR TARANDI");
    }

    private void ekipYonlendir() {
        SavanaNoktasi secili = (SavanaNoktasi) cmbNoktalar.getSelectedItem();
        if (secili != null) {
            logModel.add(0, new SavanaLog(secili.toString(), "Saha ekibi yönlendirildi.").toString());
            JOptionPane.showMessageDialog(this, secili.getBolgeAdi() + " için ekip yönlendirildi.");
        }
    }
}
