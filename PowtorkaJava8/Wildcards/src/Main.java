import java.util.List;

public class Main {
    public static void main(String[] args){

        List<String> imiona = List.of("Ola","Ula","Marek");
        List<Integer> liczby = List.of(1,2,3,4);
        System.out.println("Wypisywanie z wildcards: ");
        Wildcards.wypiszWildcards(imiona);
        Wildcards.wypiszWildcards(liczby);


        System.out.println("Wypisywanie za pomocą typu sparametryzowanego:" );
        Wildcards.wypiszParam(imiona);
        Wildcards.wypiszParam(liczby);

    }
}