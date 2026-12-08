import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class FizzBuzzTest {

    @Test
    void testNormalNumber() {
        assertEquals("1", App.convert(1));
        assertEquals("2", App.convert(2));
        assertEquals("98", App.convert(98));
    }

    @Test
    void testFizz() {
        assertEquals("Fizz", App.convert(3));
        assertEquals("Fizz", App.convert(6));
        assertEquals("Fizz", App.convert(99));
    }

    @Test
    void testBuzz() {
        assertEquals("Buzz", App.convert(5));
        assertEquals("Buzz", App.convert(10));
        assertEquals("Buzz", App.convert(100));
    }

    @Test
    void testFizzBuzz() {
        assertEquals("FizzBuzz", App.convert(15));
        assertEquals("FizzBuzz", App.convert(30));
        assertEquals("FizzBuzz", App.convert(90));
    }
    @Test
    void testSpecialNumbers() {
        assertEquals("FizzBuzz", App.convert(0));
        assertEquals("Fizz", App.convert(-3));
        assertEquals("Buzz", App.convert(-5));
        assertEquals("FizzBuzz", App.convert(-15));
        assertEquals("-1", App.convert(-1));
    }
}
