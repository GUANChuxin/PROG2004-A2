import java.util.Objects;

/**
 * Represents a visitor to the theme park.
 * Can be sorted by age and compared by unique ID.
 */
public class Visitor extends Person implements Comparable<Visitor> {
    private String ticketId;

    /**
     * Constructor for Visitor.
     * @param id Unique visitor ID
     * @param name Visitor name
     * @param age Visitor age
     * @param ticketId Ticket identification number
     */
    public Visitor(int id, String name, int age, String ticketId) {
        super(id, name, age);
        this.ticketId = ticketId;
    }

    /**
     * Convenience constructor for a visitor who has not been issued a ticket id yet.
     * The ticket id is derived from the visitor id so it is still unique and readable.
     * @param id Unique visitor ID
     * @param name Visitor name
     * @param age Visitor age
     */
    public Visitor(int id, String name, int age) {
        this(id, name, age, "T" + id);
    }

    /**
     * Returns the ticket identifier printed on this visitor's ticket.
     * @return The ticket id
     */
    public String getTicketId() {
        return ticketId;
    }

    /**
     * Natural ordering: sort visitors by age (ascending).
     * @param other The other visitor to compare
     * @return Negative if this is younger, positive if older, 0 if same age
     */
    @Override
    public int compareTo(Visitor other) {
        return Integer.compare(this.getAge(), other.getAge());
    }

    /**
     * Two visitors are considered equal if they have the same ID.
     * @param o Object to compare
     * @return true if IDs match
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Visitor visitor = (Visitor) o;
        return getId() == visitor.getId();
    }

    /**
     * Hash code consistent with equals: two visitors with the same id share a hash,
     * which is what lets a HashSet recognise the same person twice.
     * @return Hash code built from the visitor id
     */
    @Override
    public int hashCode() {
        return Objects.hash(getId());
    }

    /**
     * Returns a readable description of the visitor, used by every display method.
     * @return Formatted string with all visitor details
     */
    @Override
    public String toString() {
        return "Visitor [" + super.toString() + ", Ticket ID: " + ticketId + "]";
    }
}
