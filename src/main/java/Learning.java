import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * [Brief one-sentence description of what this class does.]
 *
 * @author Analiza Boehning
 * @version 0.1.0
 * @since 6/27/2026
 */
public class Learning {
    private List<String> books = new ArrayList<>();


    public Learning(List<String> books) {
        this.books = books;
    }

    @Override
    public String toString() {
        return "Learning{" +
                "books=" + books +
                '}';
    }

    public Learning() {

    }

    public List<String> getBooks() {
        return books;
    }

    public void setBooks(List<String> books) {
        this.books = books;
    }

    @Override
    public final boolean equals(Object o) {
        // if not an instance of learning, they can't be the same so returns false.
        if (!(o instanceof Learning learning)) {
            return false;
        }
        return Objects.equals(getBooks(), learning.getBooks());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getBooks());
    }
}
