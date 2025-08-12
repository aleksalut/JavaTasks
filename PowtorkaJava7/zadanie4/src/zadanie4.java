public class zadanie4 {
    public static void main(String[] args){
        int liczba = 150;
        try{
            if (liczba > 100){
                throw new TooFarException("Jesteś za daleko");
            }
            System.out.println("Twoja liczba to: " + liczba);
        }catch(TooFarException e){
            System.out.println("Złapano wyjątek! " + e.getMessage());
        }

    }
}
class TooFarException extends Exception{
    public TooFarException(String message){
        super(message);
    }
}

