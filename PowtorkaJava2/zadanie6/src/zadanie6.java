import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class zadanie6 {
 public static void main(String[] args){
     if(args.length == 0){
         System.out.println("Nie podano żadnych plików!");
         return;
     }
     for(int i = 0; i < args.length; i++){
         String sciezka = args[i];
         System.out.println("Czytanie pliku: " + sciezka);

     try{
         File plik = new File(sciezka);
         Scanner scanner = new Scanner(plik);
         while(scanner.hasNextLine()){
             String linia = scanner.nextLine();
             System.out.println(linia);
         }
         scanner.close();
     }catch (FileNotFoundException e){
         System.out.println("Nie znaleziono pliku: " + sciezka);
     }
     System.out.println("              ");
 }
}
}