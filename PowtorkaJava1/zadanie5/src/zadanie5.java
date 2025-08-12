public class zadanie5 {
    public static void main(String[] args) {
        int liczba = 1;
        int suma = 0;
        do {

            suma+= liczba;
            liczba++;

        } while (liczba <= 100);
        System.out.println("Suma wynosi: " + suma);

    }

}