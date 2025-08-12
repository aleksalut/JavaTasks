import java.io.File;
import java.io.IOException;
import java.math.BigInteger;
import java.util.Scanner;



public class zadanie8 {
    public static void main(String[] args){

        if(args.length < 2){
            System.out.println("Podaj przynajmniej dwa pliki!");
            return;
        }
        try{
            BigInteger liczba1 = new BigInteger(new Scanner(new File(args[0])).nextLine());
            BigInteger liczba2 = new BigInteger(new Scanner(new File(args[1])).nextLine());

            Scanner input = new Scanner(System.in);
            System.out.println("Podaj działanie: ");
            String wyrazenie = input.nextLine();

            BigInteger wynik;
            if (wyrazenie.equals("$1+$1")) {
                wynik = liczba1.add(liczba2);
            } else if (wyrazenie.equals("$1-$1")) {
                wynik = liczba1.subtract(liczba2);
            } else if (wyrazenie.equals("$1*$1")) {
                wynik = liczba1.multiply(liczba2);
            } else if (wyrazenie.equals("$1/$1")){
                wynik = liczba1.divide(liczba2);

            } else {
            System.out.println("Nieznane działanie!");
            return;

        }
        System.out.println("Wynik działania: " + wynik);

    }catch (IOException e ){
        System.out.println("Błąd odczytu pliku: " + e.getMessage());

    }catch (ArithmeticException e )

    {
        System.out.println("Błąd arytmetyczny: " + e.getMessage());
    }
    }
}
