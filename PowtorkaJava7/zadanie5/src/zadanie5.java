import java.util.InputMismatchException;
import java.util.Scanner;


public class zadanie5 {
    public static void main(String[] args){
        System.out.println("Podaj liczbę: ");
        Scanner scanner = new Scanner(System.in);
        try {
            int liczba = scanner.nextInt();


            if
            (liczba < 0) {
                throw new IllegalArgumentException("Liczba nie może być ujemna!");
            }
            System.out.println("Pierwiastek z podanej liczby: " + Math.sqrt(liczba));
        }


        catch (IllegalArgumentException e){
            System.out.println("Niepoprawne dane: " + e.getMessage());
        }

    }

}
