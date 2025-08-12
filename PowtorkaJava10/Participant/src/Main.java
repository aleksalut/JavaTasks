import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Participant> uczestnicy = new ArrayList<>();
        uczestnicy.add(new Participant("Ola","ola@gmail.com",true));
        uczestnicy.add(new Participant("Piotr","piotr@gmail.com",true));
        uczestnicy.add(new Participant("Elwira","elwira@gmail.com",true));
        uczestnicy.add(new Participant("Kinga","kinga@gmail.com",false));
        uczestnicy.add(new Participant("Patryk","patryk@gmail.com",false));
        uczestnicy.add(new Participant("Ania","ania@gmail.com",false));

        Iterator<Participant> it = uczestnicy.iterator();
        while(it.hasNext()){
            Participant p = it.next();
            if(!p.isActive()){
                it.remove();
            }
        }
        for(Participant p : uczestnicy){
            System.out.println("Uczestnik: " + p);

        }




    }
}