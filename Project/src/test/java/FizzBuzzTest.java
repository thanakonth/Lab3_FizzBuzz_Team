import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class FizzBuzzTest {

    @Test
    void ordinaryNumber() {
        assertEquals("1", FizzBuzz.convert(1));
    }

    @Test
    void multipleOfThree() {
        assertEquals("Fizz", FizzBuzz.convert(3));
    }

    @Test
    void multipleOfFive() {
        assertEquals("Buzz", FizzBuzz.convert(5));
    }

    @Test
    void multipleOfBoth() {
        assertEquals("FizzBuzz", FizzBuzz.convert(15));
    }

    @Test
    void lastNumber() {
        assertEquals("Buzz", FizzBuzz.convert(100));
    }
}
