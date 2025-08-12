public class Main {
    public static void main(String[] args) {
        zadanie3[] Figury = new zadanie3[7];
        Figury[0] = new Prostokat(4, 5);
        Figury[1] = new Prostokat(6, 9);
        Figury[2] = new Prostokat(3, 3);
        Figury[3] = new Kwadrat(4);
        Figury[4] = new Trojkat(4, 5);
        Figury[5] = new Trojkat(9, 8);
        Figury[6] = new Prostokat(2, 5);


        for (zadanie3 f : Figury) {
            System.out.println(f.getClass().getSimpleName() + " ma pole: " + f.getArea());

        }
    }
}