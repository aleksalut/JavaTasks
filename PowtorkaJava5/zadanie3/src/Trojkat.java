public class Trojkat implements zadanie3 {
    private double base;
    private double height;
    public Trojkat(double base, double height){
        this.base = base;
        this.height = height;
    }
    @Override
    public double getArea(){
        return 0.5 * base * height;
    }
    @Override
    public int compareTo(Object o){
        if(o instanceof zadanie3){
            zadanie3 other = (zadanie3) o;
            return Double.compare(this.getArea(), other.getArea());
        }
        return 0;
    }
}
