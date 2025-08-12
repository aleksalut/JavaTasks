import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class UserValidatorTest {

    @Test
    void validUsername_doesNotThrow(){
        assertDoesNotThrow(() -> UserValidator.validateUserName("admin1"));

    }
    @Test
    void tooShort_throwsIllegalArgumentException(){
        assertThrows(IllegalArgumentException.class,() -> UserValidator.validateUserName("ola"));
    }
    @Test
    void null_throwsIllegalArgumentException(){
        assertThrows(IllegalArgumentException.class,() -> UserValidator.validateUserName(null));
    }
}
