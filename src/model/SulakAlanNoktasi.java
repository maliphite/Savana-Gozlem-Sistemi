package model;

public class SulakAlanNoktasi extends SavanaNoktasi {
    private static final double KRITIK_DOLULUK = 25.0;

    public SulakAlanNoktasi(String noktaId, String bolgeAdi, double suDoluluk, double sicaklik) {
        super(noktaId, bolgeAdi, suDoluluk, sicaklik);
    }

    @Override
    public String getNoktaTuru() {
        return "Sulak Alan";
    }

    @Override
    public String durumAnaliziYap(String calismaModu) {
        double esik = "TASARRUF".equals(calismaModu) ? 30.0 : KRITIK_DOLULUK;
        if (donmaRiskiVarMi() || "ACİL".equals(calismaModu)) {
            setIsiticiAktif(true);
        }

        if (getSuDoluluk() <= esik || donmaRiskiVarMi()) {
            setAlarmAktif(true);
            return "KRİTİK UYARI [" + calismaModu + "] | Doluluk: %" + getSuDoluluk()
                    + " | Isı: " + getSicaklik() + "°C | Isıtıcı: " + (isIsiticiAktif() ? "AÇIK" : "KAPALI");
        } else if (getSuDoluluk() <= 50.0) {
            setAlarmAktif(false);
            return "ORTA SEVİYE [" + calismaModu + "] | Doluluk: %" + getSuDoluluk() + " | Isı: " + getSicaklik() + "°C";
        } else {
            setAlarmAktif(false);
            return "NORMAL [" + calismaModu + "] | Doluluk: %" + getSuDoluluk() + " | Isı: " + getSicaklik() + "°C";
        }
    }
}
