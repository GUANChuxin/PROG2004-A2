/**
 * Represents a staff member who operates attractions and performs inspections.
 */
public class Staff extends Person {
    private String position;

    /**
     * Constructor for Staff.
     * @param id Unique staff ID
     * @param name Staff name
     * @param age Staff age
     * @param position Job position (e.g. Ride Operator, Maintenance)
     */
    public Staff(int id, String name, int age, String position) {
        super(id, name, age);
        this.position = position;
    }

    public String getPosition() {
        return position;
    }

    /**
     * Performs an inspection on any inspectable object.
     * @param inspectableItem The object to inspect (ride, toilet, etc.)
     */
    public void performInspection(Inspectable inspectableItem) {
        System.out.println("Staff " + getName() + " (ID: " + getId() + ") starts inspection.");
        inspectableItem.startInspection();
        // While the inspection is running the item is closed and cannot be used.
        System.out.println("  Item status during inspection: "
                + (inspectableItem.isUnderInspection() ? "CLOSED - not in use" : "open"));
        inspectableItem.endInspection("Passed - All safety checks completed successfully");
        System.out.println("  Item status after inspection: "
                + (inspectableItem.isUnderInspection() ? "still closed" : "reopened"));
    }

    @Override
    public String toString() {
        return "Staff [" + super.toString() + ", Position: " + position + "]";
    }
}
