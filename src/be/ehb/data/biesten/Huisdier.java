package be.ehb.data.biesten;

import java.time.LocalDate;

public class Huisdier extends Dier{
    private String adres;

    public Huisdier(LocalDate geboorteDatum, String naam, String adres){
        super(geboorteDatum, naam);
        this.adres = adres;
    }

    public String getAdres() {
        return adres;
    }

    public void setAdres(String adres) {
        this.adres = adres;
    }


}
