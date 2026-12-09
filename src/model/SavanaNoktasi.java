package model;

public abstract class SavanaNoktasi {
    private String noktaId;
    private String bolgeAdi;
    private double suDoluluk;
    private double sicaklik;
    private boolean isiticiAktif;
    private boolean alarmAktif;

    public SavanaNoktasi(String noktaId, String bolgeAdi, double suDoluluk, double sicaklik) {
        this.noktaId = noktaId;
        this.bolgeAdi = bolgeAdi;
        setSuDoluluk(suDoluluk);
        setSicaklik(sicaklik);
        this.isiticiAktif = false;
        this.alarmAktif = false;
    }

    public String getNoktaId() {
        return noktaId;
    }

    public String getBolgeAdi() {
        return bolgeAdi;
    }

    public double getSuDoluluk() {
        return suDoluluk;
    }

    public void setSuDoluluk(double suDoluluk) {
        if (suDoluluk < 0 || suDoluluk > 100) {
            throw new IllegalArgumentException("Su doluluk oranı 0 ile 100 arasında olmalıdır.");
        }
        this.suDoluluk = suDoluluk;
    }

    public double getSicaklik() {
        return sicaklik;
    }

    public void setSicaklik(double sicaklik) {
        if (sicaklik < -25 || sicaklik > 55) {
            throw new IllegalArgumentException("Sıcaklık -25°C ile 55°C arasında olmalıdır.");
        }
        this.sicaklik = sicaklik;
    }

    public boolean isIsiticiAktif() {
        return isiticiAktif;
    }

    public void setIsiticiAktif(boolean isiticiAktif) {
        this.isiticiAktif = isiticiAktif;
    }

    public boolean isAlarmAktif() {
        return alarmAktif;
    }

    public void setAlarmAktif(boolean alarmAktif) {
        this.alarmAktif = alarmAktif;
    }

    public boolean donmaRiskiVarMi() {
        return sicaklik <= 2.0;
    }

    public abstract String getNoktaTuru();

    public abstract String durumAnaliziYap(String calismaModu);

    @Override
    public String toString() {
        return noktaId + " - " + bolgeAdi + " (" + getNoktaTuru() + ")";
    }
}
