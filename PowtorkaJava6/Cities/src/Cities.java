import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;

public class Cities {
    public static void main(String[] args) {
        var miasta = Arrays.asList("Kraków", "Gdynia", "Warszawa", "Wrocław", "Poznań", "Katowice");
        int wynik = policz(miasta, s -> s.length() == 6);
        System.out.println(wynik);
    }
        public static int policz (List < String > lista, StringChecker checker){
            int licznik = 0;
            for (String s : lista) {
                if (checker.check(s)) {
                    licznik++;
                }
            }
            return licznik;
        }


    }

    @FunctionalInterface
    interface StringChecker {
        boolean check(String s);
    }
