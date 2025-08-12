import java.util.*;


public class QueueDemo {
    public static void main(String[] args){
        Queue<String> queue = new LinkedList<>();
        Scanner scanner = new Scanner(System.in);
        String imieKlienta = " ";

        System.out.println("Wpisz imiona klientów: ");
        while(true){
            imieKlienta = scanner.nextLine();

        if(imieKlienta.equals("q")){
            break;
        }

            if (imieKlienta.startsWith("VIP: ")) {
                ((LinkedList<String>) queue).addFirst(imieKlienta);

            } else {
                queue.add(imieKlienta);
            }
        }
        scanner.close();

        System.out.println("Liczba klientów: " + queue.size());

        while(!queue.isEmpty()){
            String klient = queue.poll();
            System.out.println("Obsługuję: " + klient);
        }
        System.out.println("Kolejka pusta!");






    }
}
