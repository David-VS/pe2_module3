package be.ehb.data.biesten;

import java.time.LocalDate;

public class Hond extends Huisdier{

    public int aantalKwispelsPerMinuut;

    public Hond(LocalDate geboorteDatum, String naam, String adres, int aantalKwispelsPerMinuut) {
        super(geboorteDatum, naam, adres);
        this.aantalKwispelsPerMinuut = aantalKwispelsPerMinuut;
    }
}
