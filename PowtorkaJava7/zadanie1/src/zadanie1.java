import java.util.Scanner;

public class zadanie1 {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        System.out.println("Podaj godzinę: ");


        try{
            int godzina = scanner.nextInt();
            if(godzina < 0  || godzina > 24){
                throw new IllegalArgumentException("Godzina musi być w zakresie 0-24");
            }
        System.out.println("Wprowadziłeś godzinę: " + godzina);


        }catch (IllegalArgumentException e){
            System.out.println("Nieprawidłowy zakres: " + e.getMessage());

        }catch(Exception e){
            System.out.println("Nieprawidłowe dane wejściowe");
        }finally{
            System.out.println("Do zobaczenia jutro!");
            scanner.close();
        }



    }

}
