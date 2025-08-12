public class zadanie7{
    public static long silniaIteracyjnie(int n){
        assert n > 0: "Argument nie może być ujemny";
        long wynik = 1;
         for(int i = 1; i <= n; i++){
             wynik*=i;
         }
         return wynik;
    }




    public static void main(String[] args){
        int liczba = -9;
        long silnia = silniaIteracyjnie(liczba);
        System.out.println("Silnia wynosi: "+ silnia);




        }

}
