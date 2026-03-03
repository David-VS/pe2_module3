package be.ehb.data.biesten;

import java.time.LocalDate;

public class Kat extends Huisdier{
    public String ras;

    public Kat(LocalDate geboorteDatum, String naam, String adres, String ras) {
        super(geboorteDatum, naam, adres);
        this.ras = ras;
    }
}
