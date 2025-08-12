
import java.util.List;
public class Wildcards {


    public static void wypiszWildcards(List<?> lista){
        for(Object element : lista){
            System.out.println(element);
        }
    }
    public static <T> void wypiszParam(List<T> lista){
        for(T element : lista){
            System.out.println(element);
        }
    }
}
