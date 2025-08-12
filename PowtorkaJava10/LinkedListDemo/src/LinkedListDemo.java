import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class LinkedListDemo {
    public static void mian(String[] args){
        int liczbaElementow = 100000;
        List <Integer> arrayList = new ArrayList<>();
        long startArray = System.currentTimeMillis();
        for(int i = 0; i < liczbaElementow; i++){
            arrayList.add(0,i);
        }
        long koniecArray = System.currentTimeMillis();
        System.out.println("ArrayList czas: " +(koniecArray-startArray) + "ms");

        List <Integer> linkedList = new LinkedList<>();
        long startLinked = System.currentTimeMillis();
        for(int i = 0; i < liczbaElementow;i++){
            linkedList.add(0,i);
        }
        long koniecLinked = System.currentTimeMillis();
        System.out.println("LinkedList czas: " + (koniecLinked - startLinked));
    }
}
