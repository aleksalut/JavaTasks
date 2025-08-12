import javax.swing.Timer;
import javax.swing.JOptionPane;

public class Main{
    public static void main(String[] args){
        Timer timer = new Timer(5000, new TimerExample());
            timer.start();
        JOptionPane.showMessageDialog(null, "Zamknij to okno, aby zakończyć program!");

    }
}