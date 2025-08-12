public class UserValidator {
    public static void validateUserName(String username){
       if(username == null || username.length() < 5){
           throw new IllegalArgumentException("Nazwa uzytkownika musi miec minimum 5 znaków");
       }
    }

}
