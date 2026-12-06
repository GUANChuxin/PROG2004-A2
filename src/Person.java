/**
 * Abstract base class representing a person in the theme park.
 * Contains shared attributes and methods for Staff and Visitor.
 */
public abstract class Person {
    private int id;
    private String name;
    private int age;

    /**
     * Constructor for Person.
     * @param id Unique numeric identifier
     * @param name Full name of the person
     * @param age Age of the person
     */
    public Person(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = validateAge(age);
    }

    /**
     * Sets the age with validation to prevent invalid negative values.
     * @param age Age value to set
     */
    public void setAge(int age) {
        this.age = validateAge(age);
    }

    /**
     * Checks that an age is realistic before it is stored.
     * Kept private and static so the constructor and the setter share one rule
     * without the constructor calling an overridable method.
     * @param age Age value to check
     * @return The same age if it is valid
     */
    private static int validateAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be a negative number.");
        }
        return age;
    }

    // Getters: read access only, so a person's state cannot be changed from outside
    /**
     * Returns the numeric identifier of this person.
     * @return The unique identifier
     */
    public int getId() {
        return id;
    }

    /**
     * Returns the full name of this person.
     * @return The name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the age of this person.
     * @return The age, always zero or greater
     */
    public int getAge() {
        return age;
    }

    /**
     * Returns a human-readable string representation of the person.
     * @return Formatted string with all person details
     */
    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Age: " + age;
    }
}
