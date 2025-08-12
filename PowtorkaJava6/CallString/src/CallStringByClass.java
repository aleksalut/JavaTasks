import java.util.Scanner;

public class CallStringByClass implements CallString {
    @Override
    public String call(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Podaj imię: ");
        return scanner.nextLine();
    }
}
