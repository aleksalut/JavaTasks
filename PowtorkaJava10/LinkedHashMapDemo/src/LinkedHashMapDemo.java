import java.util.*;



public class LinkedHashMapDemo {
    public static void main(String[] args){
        Map<String,Integer> gracze = new TreeMap<>();
        Scanner scanner = new Scanner(System.in);
        String imieGracza = "";
        int wynikGracza = 0;
        while(!imieGracza.equals("koniec")){
            System.out.println("Podaj imię gracza (lub koniec jeśli chcesz zakończyć): " );
            imieGracza = scanner.nextLine();
            if(imieGracza.equals("koniec")){
                break;
            }
            System.out.println("Podaj wynik gracza: ");
            wynikGracza = Integer.parseInt(scanner.nextLine());



            gracze.put(imieGracza,wynikGracza);



        }
        System.out.println("\nWyniki graczy: ");
       for(Map.Entry<String,Integer> entry: gracze.entrySet()){
           System.out.println(entry.getKey() + " : " +  entry.getValue());

       }
        scanner.close();
    }


}
