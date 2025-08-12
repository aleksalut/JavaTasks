import java.util.*;

public class Participant {
    public String name;
    public String email;
    public boolean active;
    public Participant(String name, String email, boolean active){
        this.name = name;
        this.email = email;
        this.active = active;


    }

public boolean isActive(){
        return active;
}
    @Override
    public String toString() {
        return name + " (" + email + "), aktywny: " + active;
    }


}
