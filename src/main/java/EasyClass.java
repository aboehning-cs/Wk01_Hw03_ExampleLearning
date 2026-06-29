/**
 * Exercise demonstrating encapsulation using private fields.
 * This class stores a name, a count, and a score.
 *
 * @author Analiza Boehning
 * @version 0.1.0
 * @since 6/27/2026
 */
public class EasyClass {
    // FIELDS

    // set to private so outside classes are unable to access or manipulate data - 'Encapsulation'
    private String name;
    private Integer count;
    private Double score;

    // CONSTRUCTORS
    public EasyClass(String name, Integer count, Double score) {
        this.name = name;
        this.count = count;
        this.score = score;
    }

    public EasyClass(String name, Double score) {
        this.name = name;
        this.score = score;
    }

    // METHODS

    // Public getter to return the name value
    public String getName() {
        return name;
    }

    // Sets the value for name field
    public void setName(String name) {
        this.name = name;
    }

    // Returns count value
    public Integer getCount() {
        return count;
    }

    // Sets count value
    public void setCount(Integer count) {
        this.count = count;
    }

    // Returns score value
    public Double getScore() {
        return score;
    }

    // Sets count value
    public void setScore(Double score) {
        this.score = score;
    }
}
