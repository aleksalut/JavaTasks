import java.util.Scanner;



public class zadanie4 {
    public static void main(String[] args){
    System.out.println("Podaj liczbę z zakresu 1-7:");
    Scanner scanner = new Scanner(System.in);
    int n = scanner.nextInt();
        switch(n){
            case 1:
                System.out.println("Poniedziałek");
                break;
            case 2:
                System.out.println("Wtorek");
                break;
            case 3:
                System.out.println("Środa");
                break;
            case 4:
                System.out.println("Czwartek");
                break;
            case 5:
                System.out.println("Piątek");
                break;
            case 6:
                System.out.println("Sobota");
                break;
            case 7:
                System.out.println("Niedziela");
                break;
            default:
                System.out.println("Niepoprawne dane");
            break;
        }
    }
}
