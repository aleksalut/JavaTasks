public class Main{
    public static void main(String[] args){
        Car car1 = new Car("Toyota", 100) ;
        Car car2 = new Car ("BMW", 130);
        Car car3 = new Car("Fiat",80);


        car1.goTo("Kraków");
        car2.goTo("Warszawa");
        car3.goTo("Szczecin");


        car1.honk();
        car2.honk();
        car3.honk();


        System.out.println("\nKtóry samochód jest najszybszy?");
        Car fastest = (car1.compareTo(car2) > 0) ? car1: car2;
        fastest = ( fastest.compareTo(car3) > 0) ? fastest : car3;
        System.out.println("-> " + fastest );

        }




}



