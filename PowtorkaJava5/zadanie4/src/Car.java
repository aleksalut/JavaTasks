public class Car extends Vehicle implements zadanie4,Comparable<Car>{
    private String location;
    private int speed;
    public Car(String brand, int speed){
        super(brand);
        this.location = DEFAULT_LOCATION;
        this.speed = speed;

    }
    @Override
    public void goTo(String destination){
        System.out.println(brand + " jedzie z " + location + " do " + destination + " z prędkościa: " + speed+ " km/h.");

        }
        @Override public void honk(){
        System.out.println(brand + " robi: beep, beep!");
    }
    @Override
    public int compareTo(Car other){
        return Integer.compare(this.speed, other.speed);
    }
    @Override
    public String toString(){
        return brand + " (" + speed + " km/h)";
    }

}
