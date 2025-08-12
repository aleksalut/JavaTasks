public class Main{
    public static void main(String[] args){
        Queue<String> kolejka = new Queue<>();
        kolejka.enqueue("Ola");
        kolejka.enqueue("Ania");
        kolejka.enqueue("Michał");




        System.out.println("Kto pierwszy: " + kolejka.peek());
        System.out.println("Rozmiar: " + kolejka.size());
        System.out.println("Czy jest pusta: " + kolejka.isEmpty());



    }





}