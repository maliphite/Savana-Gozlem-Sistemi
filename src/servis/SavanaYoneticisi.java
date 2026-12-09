package servis;

import model.*;
import java.io.*;
import java.util.ArrayList;

public class SavanaYoneticisi {
    private static final String DOSYA_ADI = "noktalar.txt";
    private final ArrayList<SavanaNoktasi> noktalar = new ArrayList<>();

    public SavanaYoneticisi() {
        dosyadanYukle();
    }

    public ArrayList<SavanaNoktasi> getNoktalar() {
        return noktalar;
    }

    public void noktaEkle(SavanaNoktasi nokta) {
        noktalar.add(nokta);
        dosyayaKaydet();
    }

    public void dosyayaKaydet() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(DOSYA_ADI))) {
            for (SavanaNoktasi n : noktalar) {
                String tip = (n instanceof GozlemIstasyonu) ? "GOZLEM" : "SULAK";
                pw.println(tip + "|" + n.getNoktaId() + "|" + n.getBolgeAdi() + "|" + n.getSuDoluluk() + "|" + n.getSicaklik());
            }
        } catch (IOException e) {
            throw new RuntimeException("Veriler kaydedilemedi: " + e.getMessage());
        }
    }

    private void dosyadanYukle() {
        File dosya = new File(DOSYA_ADI);
        if (!dosya.exists()) {
            noktalar.add(new SulakAlanNoktasi("SV-01", "Kuzey Sulak Alanı", 65.0, 21.0));
            noktalar.add(new SulakAlanNoktasi("SV-02", "Doğu Vadi Su Noktası", 18.0, 1.5));
            noktalar.add(new GozlemIstasyonu("GZ-03", "Güney Gözlem Kulesi", 50.0, 24.0));
            dosyayaKaydet();
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(dosya))) {
            String satir;
            while ((satir = br.readLine()) != null) {
                String[] p = satir.split("\\|");
                if (p.length == 5) {
                    double doluluk = Double.parseDouble(p[3]);
                    double sicaklik = Double.parseDouble(p[4]);
                    if ("GOZLEM".equals(p[0])) {
                        noktalar.add(new GozlemIstasyonu(p[1], p[2], doluluk, sicaklik));
                    } else {
                        noktalar.add(new SulakAlanNoktasi(p[1], p[2], doluluk, sicaklik));
                    }
                }
            }
        } catch (IOException | NumberFormatException e) {
            noktalar.clear();
            noktalar.add(new SulakAlanNoktasi("SV-01", "Kuzey Sulak Alanı", 65.0, 21.0));
        }
    }
}
