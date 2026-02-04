import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AddTwoNumbersTest {

    @Test
    void testAdd() {
        assertEquals(30, AddTwoNumbers.add(10, 20));
    }
}
