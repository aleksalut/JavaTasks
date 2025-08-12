import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        StringInput  inputFromUser = () -> {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Wpisz coś: ");
            return scanner.nextLine();
        };
        StringInput nothing = () ->"Nothing";

        Reader.wrapped(inputFromUser);
        Reader.wrapped(nothing);
    }
}