import java.util.Scanner;

public class zadanie3 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        String[] slowa = new String[5];
        int licznik = 0;
        while(licznik < slowa.length){
            System.out.println("Wpisz nowe słowo: ");
            String noweSlowo = scanner.nextLine();

            boolean juzIstnieje = false;
            for(int i = 0; i < slowa.length; i++){
                if(slowa[i]!= null && slowa[i].equals(noweSlowo)){
                    System.out.println("To słowo już zostało wpisane");
                    juzIstnieje = true;
                    break;


                }
            }
            if(!juzIstnieje){
                slowa[licznik] = noweSlowo;
                licznik++;

            }


        }
        System.out.println("Wszystkie słowa: ");
        for(String s : slowa){
            System.out.println(s);
        }
    }
}
