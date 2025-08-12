import java.util.Random;
public class zadanie10 {
    public static void main(String[] args) {
        Random random = new Random();
        int[][] tablica = new int[3][4];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                tablica[i][j] = random.nextInt(100);

            }
        }
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(tablica[i][j] + "\t");

            }
            System.out.println();
        }
    }
}