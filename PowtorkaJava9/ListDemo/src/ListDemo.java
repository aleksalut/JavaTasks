import java.util.*;
import java.util.Collection;



public class ListDemo {
    public static void main(String[] args){
    List<Integer> liczby = new ArrayList<>();
    Random random = new Random();
    for(int i = 0; i< 20;i++)

    {
        int losowa = random.nextInt(100) + 1;
        liczby.add(losowa);
    }

    liczby.add(0,3);
    liczby.add(33);
    Collections.sort(liczby);
    int size = liczby.size();
    double mediana;
    if(size % 2 == 1){
        mediana = liczby.get(size/2);
    }else{
        int mid1 = liczby.get(size/2 - 1);
        int mid2 = liczby.get(size/2);
        mediana = (mid1 + mid2)/2.0;
    }
    System.out.println("Mediana wynosi: " + mediana);
    liczby.forEach(System.out::println);

}


}

