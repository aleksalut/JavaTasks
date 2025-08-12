import java.util.Scanner;
import java.util.Random;




public class zadanie9 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        System.out.println("Ile liczb chcesz wylosować? ");
        int n = scanner.nextInt();

        int[] tablica = new int[n];


        for(int i =0; i < n; i++){
            tablica[i] = random.nextInt(100);
        }
        System.out.println("\nPrzed sortowaniem: ");
        for(int i =0; i < n; i++){
            System.out.println(tablica[i] + " ");
        }
        for(int i =0; i < n -1; i++){
            for(int j = 0; j < n  - 1; j++){
                if(tablica[i] < tablica[j]){
                    int temp = tablica[j];
                    tablica[j] = tablica[j + 1];
                    tablica[j + 1] = temp;

                }
            }
        }
      System.out.println("\n\nPo sortowaniu: ");
        for(int i = 0; i < n; i++){
            System.out.println(tablica[i] + " ");
        }
        System.out.println();
    }
}
