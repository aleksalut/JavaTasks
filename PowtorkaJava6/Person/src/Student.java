public class Student implements Named,Person{
    @Override
    public String getName(){
        return Named.super.getName();
    }
}
