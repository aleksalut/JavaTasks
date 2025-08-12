public class Main {
    public static void main(String[] args){
        zadanie2 s1 = new zadanie2();
        s1.setName("Ania");
        s1.setAge(22);
        s1.setHeight(175.5);



        zadanie2 s2 = new zadanie2 ("Ola",20,161.5);
        System.out.println("Student 1: " + s1.getName() + ", wiek: " + s1.getAge() + ", wzrost: " + s1.getHeight());
        System.out.println("Student 2: " + s2.getName() + ", wiek: " + s2.getAge() + ", wzrost: " + s2.getHeight());

    }

}