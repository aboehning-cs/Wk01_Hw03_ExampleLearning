import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * This class contains unit tests using methods to verify validity and set changes in EasyClass.
 *
 * @author Analiza Boehning
 * @version 0.1.0
 * @since 6/28/2026
 */
class EasyClassTest {

    @BeforeEach
    void setUp() {
    }

    @AfterEach
    void tearDown() {
    }

    // Verify getName() will return the name stored
    @Test
    void getName() {
        // Here we are creating 'easyOne' and passing in a string and double type.
        EasyClass easyOne = new EasyClass("Analiza", 95.5);
        assertEquals("Analiza", easyOne.getName());
    }

    // Creates an object named Rainbow, checks if the name is stored correctly, and then changes the name.
    @Test
    void setName() {
        EasyClass easyOne = new EasyClass("Rainbow", 75.5);
        easyOne.setName("Analiza");
        assertEquals("Analiza", easyOne.getName());
    }

    // Create easyOne object and verify it equals the count value
    @Test
    void getCount() {
        EasyClass easyOne = new EasyClass("Analiza", 13, 95.5);
        assertEquals(13, easyOne.getCount());
    }

    // Updates object count
    @Test
    void setCount() {
        EasyClass easyOne = new EasyClass("Analiza", 13, 95.5);
        easyOne.setCount(21);
        assertEquals(21, easyOne.getCount());
    }

    // Verify getScore() will return the stored score value
    @Test
    void getScore() {
        EasyClass easyOne = new EasyClass("Analiza", 13, 95.5);
        assertEquals(95.5, easyOne.getScore(), 0);
    }

    // Update object score
    @Test
    void setScore() {
        EasyClass easyOne = new EasyClass("Analiza", 13, 95.5);
        easyOne.setScore(75.5);
        assertEquals(75.5, easyOne.getScore(), 0);
    }
}