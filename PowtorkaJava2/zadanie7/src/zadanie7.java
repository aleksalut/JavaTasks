import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;
import java.io.FileWriter;

public class zadanie7 {
    public static void main(String[] args){
        if(args.length == 0){
            System.out.println("Tu nie ma żadnych plików!");
            return;


        }
        StringBuilder wszystko = new StringBuilder();
        for(int i = 0; i < args.length; i++) {
            String sciezka = args[i];
            System.out.println("Czytanie pliku: " + sciezka);


            Scanner scanner = null;
            try {
                File plik = new File(sciezka);
                scanner = new Scanner(plik);
                while (scanner.hasNextLine()) {
                    String linia = scanner.nextLine();
                    wszystko.append(linia).append("\n");

                }
                scanner.close();
            } catch (IOException e) {
                System.out.println("Błąd odczytu pliku");
            }
        }


            try {
                FileWriter zapis = new FileWriter("wynik.txt");
                zapis.write(wszystko.toString());
                zapis.close();
                System.out.println("Zapisano w nowym pliku!");
            } catch(IOException e ){
                System.out.println("Błąd zapisu:" + e.getMessage());

        }


            System.out.println();

        System.out.println("Zawartość wszystkich plików razem: ");
        System.out.println(wszystko.toString());
    }
}
