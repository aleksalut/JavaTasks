import java.util.*;

public class Main {
    public static void main(String[] args) {
        Map<Character,Integer> lancuch = new TreeMap<>();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Wpisz tekst: ");
        String wpis = scanner.nextLine();

        String wpisBezSpacji = wpis.replaceAll("\\s","");
        wpisBezSpacji = wpisBezSpacji.toLowerCase();

        for(char c : wpisBezSpacji.toCharArray()){
            if(lancuch.containsKey(c)){
                lancuch.put(c, lancuch.get(c) + 1);
            }else{
                lancuch.put(c,1);
            }


        }
        lancuch.forEach((k,v) -> System.out.println(k + ": " + v));


    }
}