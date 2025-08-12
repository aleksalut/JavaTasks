import java.util.*;
import java.util.Scanner;

public class HashSetDemo {
    public static void main(String[] args){
        System.out.println("Wpisz tutaj ciąg słów: ");
        Scanner scanner = new Scanner(System.in);
        String linia = scanner.nextLine();
        String[] slowa = linia.split(" ");
        Set <String> elementy = new HashSet<>();
        for(String s : slowa){
            elementy.add(s);
        }
        System.out.println("Słowa:");
        elementy.forEach(System.out::println);

    }
}
