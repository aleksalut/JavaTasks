import java.util.Arrays;

public class Main{
    public static <T> void swap(T[] array, int i, int j){
        if(i < 0 || j < 0 || i > array.length || j >array.length){
            throw new IndexOutOfBoundsException("Nieprawidłowe indeksy");
        }

        T temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
     public static void main(String[] args){
        String[] wyrazy = {"lis", "kot","pies","królik"};
        Integer[] liczby = {1,2,3,4,5};

        System.out.println("Przed: " + Arrays.toString(liczby));

        swap(liczby,1,3);

        System.out.println("Po: " + Arrays.toString(liczby));

         System.out.println("Przed: " + Arrays.toString(wyrazy));
         swap(wyrazy,1,3);
         System.out.println("Po: " + Arrays.toString(wyrazy));


     }







}