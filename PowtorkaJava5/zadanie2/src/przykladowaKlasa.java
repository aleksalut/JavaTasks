public class przykladowaKlasa implements zadanie2 {

    @Override
    public void wydrukuj(String imie){
        System.out.println("Imię: " + imie);
    }
    @Override
    public int dodaj(int liczba1,int liczba2){
        int suma = liczba1 + liczba2;
        return suma;

    }

}
