public class Main{
    public static void main(String[] args){
        Stack <String> stos = new Stack<>();


        stos.push("A");
        stos.push("B");
        stos.push("c");

        System.out.println("Peek: " + stos.peek());
        System.out.println("Rozmiar: " + stos.size());


        System.out.println("Iteracja po stosie: ");
        for(String s : stos){
            System.out.println(s);
        }

    }
}