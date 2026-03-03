package be.ehb.data;

//extends -> beursstudent gaat alles overnemen van een student
public class BeursStudent extends Student{
    private String uitbetalingsinstelling;

    public BeursStudent(String uitbetalingsinstelling){
        super();//constructor van de klasse waar je van overneemt
        this.uitbetalingsinstelling = uitbetalingsinstelling;
    }

    public BeursStudent(String voornaam, String achternaam, String uitbetalingsinstelling) {
        super(voornaam, achternaam);
        this.uitbetalingsinstelling = uitbetalingsinstelling;
    }

    public String getUitbetalingsinstelling(){
        return this.uitbetalingsinstelling;
    }

    public void setUitbetalingsinstelling(String uitbetalingsinstelling){
        this.uitbetalingsinstelling = uitbetalingsinstelling;
    }



}
