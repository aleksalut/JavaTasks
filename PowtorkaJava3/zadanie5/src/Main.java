public class Main {
    public static void main(String[] args){
        zadanie5 p1 = new zadanie5("Ola", 4500.0, "2020-05-01", new HomeAddress("Różana", "Kraków"));
        zadanie5 p2 = new zadanie5("Marek", "2019-03-12", new HomeAddress("Leśna", "Gdańsk"));
        zadanie5 p3 = new zadanie5("Ania", 5200.0, "2021-08-22", new HomeAddress("Polna", "Poznań"));

        zadanie5[] pracownicy = {p1, p2, p3};
        System.out.println("Informacje o wszystkich praccownikach przed podwyżką: ");
        for(zadanie5 p : pracownicy){
            System.out.println(p.getInfo());
        }
        System.out.println("\nPrzyznano podwyżkę o 10%!");
        for(zadanie5 p : pracownicy){
            p.raiseSalary(10);
        }


        System.out.println("Informacje o pracownikach po podwyżce: ");
        for(zadanie5 p : pracownicy){
            System.out.println(p.getInfo());
        }
    }




}