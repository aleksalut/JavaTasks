public class Prostokat implements zadanie3 {
    private double height;
    private double width;

    public Prostokat(double height, double width){
        this.height = height;
        this.width = width;
    }
    @Override
    public double getArea(){
        return width * height;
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
