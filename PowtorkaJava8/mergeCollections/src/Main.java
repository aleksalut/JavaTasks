import java.util.*;
public class Main {
    public static void main(String[] args){
        List<String> lista1 = List.of("Ania" ,"Michał", "Gosia");
        List<String> lista2 = List.of("Ela","Edyta","Magda");
        Set<String> wynik = mergeCollections.merged(lista1,lista2);
        System.out.println(wynik);

    }

}