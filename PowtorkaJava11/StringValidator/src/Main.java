
public class Main {
    public static void main(String[] args) {
      assert  StringValidator.isEmptyOrNull(null);
      assert StringValidator.isEmptyOrNull("");
      assert StringValidator.isEmptyOrNull("czesc");



      System.out.println("Testy przeszły pomyślnie");






    }
}