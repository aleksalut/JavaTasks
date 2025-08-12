import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class PrimeCheckerTest {

    private final PrimeChecker checker = new PrimeChecker();

    @ParameterizedTest
    @ValueSource(ints = {2, 3, 5, 7, 11, 13, 17})
    void shouldReturnTrueForPrimeNumbers(int number) {
        assertTrue(checker.isPrime(number), number + " powinno być liczbą pierwszą");
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 4, 6, 8, 9, 15, 21})
    void shouldReturnFalseForNonPrimeNumbers(int number) {
        assertFalse(checker.isPrime(number), number + " nie powinno być liczbą pierwszą");
    }
}
