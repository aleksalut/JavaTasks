import java.util.Arrays;


public class Sorting {
            public static void main(String[] args){
    var dni = new String[] {"Poniedziałek","Wtorek","Środa","Czwartek","Piątek"};
    Arrays.sort(dni, (a,b)->Integer.compare(a.length(),b.length()));

    for(String dzien : dni)

    {
        System.out.println(dzien);
    }
    }
}
