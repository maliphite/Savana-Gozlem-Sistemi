package model;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class SavanaLog {
    private final String saat;
    private final String noktaBilgisi;
    private final String mesaj;

    public SavanaLog(String noktaBilgisi, String mesaj) {
        this.saat = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        this.noktaBilgisi = noktaBilgisi;
        this.mesaj = mesaj;
    }

    @Override
    public String toString() {
        return "[" + saat + "] " + noktaBilgisi + " -> " + mesaj;
    }
}
