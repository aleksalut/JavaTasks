//Napisz program, który utworzy 10-elementową tablicę liczb całkowitych i wypełni ją wartościami losowymi z przedziału {-20, …, 20} oraz:
//
//wyznaczy najmniejszy i największy element w tablicy
//
//wyznaczy średnią arytmetyczną elementów w tablicy
//
//wyznaczy ile elementów jest mniejszych, a ile większych od średniej
//
//wyznaczy ile razy każda liczb powtarza się w tablicy

import java.util.Random;
public class zadanie7 {
    public static void main(String[] args) {
        int[] tablica = new int[10];
        Random losuj = new Random();
        int min = -20;
        int max = 20;


        for(int i = 0; i < 10; i++){
            tablica[i] = losuj.nextInt(max - min + 1) + min;

        }
        for(int i = 0; i < 10; i++){
            System.out.println("tablica["+ i +"]=" + tablica[i]);
        }
    int najmniejszyElement = tablica[0];
     int najwiekszyElement = tablica[0];


     for(int i = 0; i < 10; i++){
         if(najmniejszyElement > tablica[i]){
             najmniejszyElement = tablica[i];
         }
     }
     System.out.println("Najmniejszy element: " + najmniejszyElement);
     for(int i = 0; i < 10; i++){
         if(najwiekszyElement < tablica[i]){
             najwiekszyElement = tablica[i];
         }
     }
        System.out.println("Najwiekszy element: " + najwiekszyElement);


     int sumaWartosci= 0;
     for(int i =0; i < 10; i++){
         sumaWartosci= sumaWartosci+ tablica[i];
     }
     System.out.println("Suma: " + sumaWartosci);
     double srednia = sumaWartosci/10;
     System.out.println("Srednia: " + srednia);


     int liczbaMniejszych = 0;
     int liczbaWiekszysch = 0;
     for(int i = 0; i < 10; i++){
         if(tablica[i]< srednia){
    liczbaMniejszych++;
         }
     }
         System.out.println("Liczba elementów mniejszych od śrdniej: " + liczbaMniejszych);
          for(int i = 0; i < 10; i++){
              if(tablica[i] > srednia){
                  liczbaWiekszysch++;
              }
          }
          System.out.println("Liczba elemntów większych niż średnia: " + liczbaWiekszysch);

       for(int i =0; i < 10; i++ ){
           boolean juzLiczone = false;
           for(int j = 0; j <i; j++){
               if(tablica[i] == tablica[j]){
                   juzLiczone = true;
                   break;

               }
           }
           if(!juzLiczone){
               int licznik = 0;
               for(int j = 0; j < 10;j++){
                   if(tablica[i] == tablica[j]){
                       licznik++;
                   }
               }
               System.out.println("Liczba: " + tablica[i] + " powtarza się: " + licznik + " razy ");
           }
        }



    }
}