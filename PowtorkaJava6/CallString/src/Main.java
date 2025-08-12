import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        CallString byClass = new CallStringByClass();
        String name = byClass.call();
        System.out.println("Imię przez klasę: " + name);


        CallString byLambda = () -> {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Podaj imię: ");
            return scanner.nextLine();


        };
        String name2 = byLambda.call();
        System.out.println("Imię przez lambdę: " + name2);
    }
}