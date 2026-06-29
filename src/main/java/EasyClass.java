/**
 * Exercise demonstrating encapsulation using private fields.
 * This class stores a name, a count, and doubled scores.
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

    // Public setter that uses that private field we declared above and belongs to the object
    // 'name' on the right-side is the parameter; or incoming value
    public void setName(String name) {
        this.name = name;
    }

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    public Double getScore() {
        return score;
    }

    public void setScore(Double score) {
        this.score = score;
    }
}
