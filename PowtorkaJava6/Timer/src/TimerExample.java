
import javax.swing.Timer;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JOptionPane;

public class TimerExample implements ActionListener{
    @Override
    public void actionPerformed(ActionEvent e){
        System.out.println("Minęło 5 sekund!");
    }


}
