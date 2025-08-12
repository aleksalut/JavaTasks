import java.util.HashSet;
import java.util.*;

public class mergeCollections {
public static  <T> Set<T> merged(Collection<T> c1, Collection<T> c2){
    Set<T> wynik = new HashSet<>();
    wynik.addAll(c1);
    wynik.addAll(c2);
    return wynik;
}

}
