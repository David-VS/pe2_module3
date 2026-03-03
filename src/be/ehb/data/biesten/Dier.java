package be.ehb.data.biesten;

import java.time.LocalDate;

public class Dier {
    private LocalDate geboortedatum;
    private String naam;

    public Dier() {
        this.geboortedatum = LocalDate.now();
        this.naam = "Bruno";
    }

    public Dier(LocalDate geboortedatum, String naam) {
        this.geboortedatum = geboortedatum;
        this.naam = naam;
    }

    public LocalDate getGeboortedatum() {
        return geboortedatum;
    }

    public String getNaam() {
        return naam;
    }

    public void setNaam(String naam) {
        this.naam = naam;
    }

    //dit komt uit bovenliggende klasse (Object)
    //override -> maak de functie opnieuw voor Dieren specifiek
    @Override
    public String toString() {
        return this.naam + " is geboren op " + this.geboortedatum;
    }


}
