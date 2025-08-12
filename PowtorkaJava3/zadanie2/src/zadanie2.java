
//Utwórz klasę Student reprezentującą człowieka.
// Student musi posiadać takie pola instancji jak age, name i height.
// Klasa powinna zawierać jeden pusty konstruktor oraz drugi wymagający podania wszystkich pól. Należy zastosować zasady hermetyzacji.
// W pliku Main.java stwórz nową instancję klasy używając każdego konstruktora.

public class zadanie2 {
    private String name;
    private int age;
    private double height;

    public zadanie2(){

    }

    public zadanie2(String imie, int age, double height){
        this.name = name;
        this.age = age;
        this.height = height;
    }
  public String getName()  {
        return name;
  }
    public int getAge(){
        return age;
    }


    public double getHeight(){
        return height;
    }

    public void setName(String name){
        this.name = name;
    }
    public void setAge(int age){
        this.age = age;
    }
    public void setHeight(double height){
        this.height = height;
    }

}



