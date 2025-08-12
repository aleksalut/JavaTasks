import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.FileWriter;
import java.io.BufferedWriter;

public class zadanie3 {
    public static void main(String[] args) {
        try (
                BufferedReader reader = new BufferedReader(new FileReader("src/liczby.txt"));
                BufferedWriter writer = new BufferedWriter(new FileWriter("src/wynik.txt"))
        ) {
            String line;
            while ((line = reader.readLine()) != null) {
                try {
                    int liczba = Integer.parseInt(line);
                    int potega = liczba * liczba;
                    writer.write(String.valueOf(potega));
                    writer.newLine();
                } catch (NumberFormatException e) {

                    System.err.println("Nieprawidłowa liczba: " + line);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

