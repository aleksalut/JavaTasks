import java.util.Scanner;

public class zadanie5 {
    public static void main(String[] args){
        String[] tablica = new String[5];
        Scanner scanner = new Scanner(System.in);
        StringBuilder wynik = new StringBuilder();
        for(int i = 0; i < 5; i++){
            System.out.println("Podaj wyraz: ");
            tablica[i] = scanner.nextLine();
            wynik.append(tablica[i]);

        }
        System.out.println("Połączony tekst: " + wynik.toString());
    }
}
