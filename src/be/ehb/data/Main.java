package be.ehb.data;

import be.ehb.data.biesten.Dier;

import java.time.LocalDate;

public class Main {

    static void main() {

        Dier d1 = new Dier();
        Dier d2 = new Dier(LocalDate.parse("1980-05-20"), "Geofrey");

        IO.println(d2.getGeboortedatum());
        IO.println(d2);



        /*
        Student s1 = new Student();
        IO.println(Student.aantalStudenten);
        IO.println(s1.getVoornaam());
        Student s2 = new Student();
        Student s3 = new Student();

        IO.println(Student.getAantalStudenten());

        IO.println(MathUtils.tweedeMacht(5));
        IO.println(MathUtils.tweedeMacht(3));

        BeursStudent bs = new BeursStudent();
        bs.setUitbetalingsinstelling("Vlaamse overheid");
        InternationaleStudent is = new InternationaleStudent();
        IO.println(Student.getAantalStudenten());
        //*/

    }
}
