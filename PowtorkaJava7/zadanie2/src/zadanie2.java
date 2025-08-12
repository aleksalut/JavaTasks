import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class zadanie2 {
    public static void main(String[] args){
        try(BufferedReader reader = new BufferedReader(new FileReader("kafka.txt"))){
            String linia;
            while((linia = reader.readLine())!=null){
                System.out.println(linia);
            }

        }catch(IOException e){
            e.printStackTrace();
        }
    }
}
