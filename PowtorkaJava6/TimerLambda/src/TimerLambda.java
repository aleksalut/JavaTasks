import javax.swing.*;
import java.awt.event.*;


public class TimerLambda {
    public static void main(String[] args){
        Timer timer = new Timer(5000, e -> System.out.println("Minęło 5 sekund"));
        timer.start();



        JOptionPane.showMessageDialog(null, "Zamknij to okno żeby zakończyc program");
    }
}
