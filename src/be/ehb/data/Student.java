package be.ehb.data;

import java.time.LocalDate;

//zie dit als het maken van een nieuw type
public class Student {
    //welke informatie heeft een student?
    //state
    //final -> zoals const in javascript
    //eens ingesteld kan je dit niet meer wijzigen
    private final int studentenNummer;
    public String voornaam;//niet static, voor elke student aparte waarde in het geheugen
    public String achternaam;
    public static int aantalStudenten;//gedeeld voor de volledige klasse

    //wat uitvoeren?
    //-> functies

    //Hoe maak ik een specifieke student?
    //constructor -> speciale functie om iets aan te maken
    public Student(){
        aantalStudenten++;
        studentenNummer = 0;
        voornaam = "Bob";
        achternaam = "standaard";
    }

    public Student(String voornaam, String achternaam){
        aantalStudenten++;
        this.studentenNummer = 0;
        this.voornaam = voornaam;
        this.achternaam = achternaam;
    }

    public Student(int studentenNummer, String voornaam, String achternaam) {
        aantalStudenten++;
        this.studentenNummer = studentenNummer;
        this.voornaam = voornaam;
        this.achternaam = achternaam;
    }

    //getter -> vraagt waarde van een variabele op
    public int getStudentenNummer(){
        return this.studentenNummer;
    }

    //setter -> verandert de waarde van iets
    public void setAchternaam(String achternaam){
        this.achternaam = achternaam;
    }

    public String getVoornaam() {
        return voornaam;
    }

    public void setVoornaam(String voornaam) {
        this.voornaam = voornaam;
    }

    public static int getAantalStudenten() {
        return aantalStudenten;
    }
    //gebruikt door o.a. println()
    //hoe geef je het object weer als tekst
    @Override
    public String toString() {
        return "Student{" +
                "voornaam='" + voornaam + '\'' +
                ", achternaam='" + achternaam + '\'' +
                '}';
    }
}
