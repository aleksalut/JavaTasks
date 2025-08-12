import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class zadanie1 {

    public static void main(String[] args){
        LocalDate data1 = LocalDate.of(2024, 10, 01);
        LocalDate data2 = LocalDate.of(2025, 07, 8);
        LocalDate data3 = LocalDate.of(2024, 5, 21);
        long dni = ChronoUnit.DAYS.between(data1,data2);
        long czas = ChronoUnit.DAYS.between(data3,data2);

        System.out.println("Dni między dwiema datami: " + dni);
        System.out.println("Czas między tymi datami: " + czas);


    }
}
