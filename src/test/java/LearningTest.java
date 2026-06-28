import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * [Brief one-sentence description of what this class does.]
 *
 * @author Analiza Boehning
 * @version 0.1.0
 * @since 6/27/2026
 */
class LearningTest {

    @BeforeEach
    void setUp() {
    }

    @AfterEach
    void tearDown() {
    }

    @Test
    void equalityTest() {
        List<String> books = new ArrayList<>();
        books.add("Awesome Sauce");
        Learning learningOne = new Learning();
        Learning learningTwo = new Learning();

        assertEquals(learningOne, learningTwo);
    }

    @Test
    void getBooks() {
        List<String> books = new ArrayList<>();
        String as = "Awesome Sauce";
        books.add(as);
        Learning learningOne = new Learning();
        learningOne.setBooks(books);
        assertEquals(books, learningOne.getBooks());
        assertEquals(as, learningOne.getBooks().getFirst());
    }

    @Test
    void setBooks() {
        List<String> books = new ArrayList<>();
        books.add("Awesome Sauce");
        Learning learningOne = new Learning();
        assertEquals(0, learningOne.getBooks().size());
        learningOne.setBooks(books);
        assertNotEquals(0, learningOne.getBooks().size());
        assertEquals(1, learningOne.getBooks().size());
    }
}