package model;

public class GozlemIstasyonu extends SavanaNoktasi {
    private static final double KRITIK_DOLULUK = 15.0;

    public GozlemIstasyonu(String noktaId, String bolgeAdi, double suDoluluk, double sicaklik) {
        super(noktaId, bolgeAdi, suDoluluk, sicaklik);
    }

    @Override
    public String getNoktaTuru() {
        return "Gözlem İstasyonu";
    }

    @Override
    public String durumAnaliziYap(String calismaModu) {
        if (donmaRiskiVarMi() || "ACİL".equals(calismaModu)) {
            setIsiticiAktif(true);
        }

        if (getSuDoluluk() <= KRITIK_DOLULUK || getSicaklik() >= 42.0 || donmaRiskiVarMi()) {
            setAlarmAktif(true);
            return "ACİL MÜDAHALE [" + calismaModu + "] | Su: %" + getSuDoluluk() + " | Isı: " + getSicaklik() + "°C";
        } else {
            setAlarmAktif(false);
            return "STABİL [" + calismaModu + "] | Su: %" + getSuDoluluk() + " | Isı: " + getSicaklik() + "°C";
        }
    }
}
