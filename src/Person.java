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
        setAge(age);
    }

    /**
     * Sets the age with validation to prevent invalid negative values.
     * @param age Age value to set
     */
    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be a negative number.");
        }
        this.age = age;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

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
