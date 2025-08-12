
import java.util.Scanner;
public class zadanie2 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Podaj tekst: ");
        String tekst = scanner.nextLine();
        for(int i = 0; i <tekst.charAt(i); i++){
            char znak = tekst.charAt(i);
            if (znak == 'a' || znak == 'e' || znak == 'i' || znak == 'o' || znak == 'u' || znak == 'y' ||
                    znak == 'A' || znak == 'E' || znak == 'I' || znak == 'O' || znak == 'U' || znak == 'Y' ||
                    znak == 'ą' || znak == 'ę' || znak == 'Ą' || znak == 'Ę') {
                System.out.println("Znak: " + znak + " to samogłoska i stoi na pozycji: " + i);
            }

        }

    }
}
