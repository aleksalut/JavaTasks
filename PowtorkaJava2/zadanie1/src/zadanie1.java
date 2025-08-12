//metoda podłańcuchów, przekształcanie zdań

public class zadanie1 {
    public static void main(String[] args){
        String zdanie = "Java to wspaniały język";
        String nowaCzesc = "najlepszy";
        String wynik = zdanie.substring(0,8 ) + nowaCzesc  + zdanie.substring(17);
        System.out.println(wynik);

    }
}
