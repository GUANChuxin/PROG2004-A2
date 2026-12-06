import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * Abstract base class for all park attractions (rides and shows).
 * Contains shared state: waiting line, visit history, operator, and cycle counter.
 */
public abstract class Attraction {
    private final String attractionId;
    private final String name;
    private final int maxVisitorsPerCycle;
    private Staff operator;
    private int cycleCount;
    private final Queue<Visitor> waitingLine;
    private final List<Visitor> visitHistory;

    /**
     * Constructor for Attraction.
     * @param attractionId Unique identifier for the attraction
     * @param name Display name of the attraction
     * @param maxVisitorsPerCycle Maximum visitors served in one cycle
     */
    public Attraction(String attractionId, String name, int maxVisitorsPerCycle) {
        this.attractionId = attractionId;
        this.name = name;
        this.maxVisitorsPerCycle = maxVisitorsPerCycle;
        this.cycleCount = 0;
        this.waitingLine = new LinkedList<>();
        this.visitHistory = new ArrayList<>();
    }

    /**
     * Assign a staff member as the operator of this attraction.
     * @param staff Staff member to assign
     */
    public void assignOperator(Staff staff) {
        this.operator = staff;
        System.out.println("Assigned operator " + staff.getName() + " to " + name);
    }

    /**
     * Remove the current operator from this attraction.
     */
    public void removeOperator() {
        if (operator != null) {
            System.out.println("Removed operator " + operator.getName() + " from " + name);
            this.operator = null;
        } else {
            System.out.println("No operator assigned to " + name);
        }
    }

    // --- Waiting line methods (Part 3) ---
    /**
     * Add a visitor to the end of the waiting line.
     * @param visitor Visitor to join the queue
     */
    public void addVisitorToQueue(Visitor visitor) {
        waitingLine.offer(visitor);
        System.out.println("Visitor " + visitor.getName() + " joined the queue for " + name);
    }

    /**
     * Remove and return the next visitor from the front of the line.
     * @return Next visitor, or null if line is empty
     */
    public Visitor pollNextVisitor() {
        Visitor next = waitingLine.poll();
        if (next != null) {
            System.out.println("Next visitor served from " + name + ": " + next.getName());
        } else {
            System.out.println("No visitors waiting in line for " + name);
        }
        return next;
    }

    /**
     * Print all visitors currently in the waiting line, in order.
     */
    public void displayWaitingLine() {
        System.out.println("=== Waiting line for " + name + " (" + waitingLine.size() + " visitors) ===");
        for (Visitor v : waitingLine) {
            System.out.println("  " + v);
        }
    }

    // --- Visit history methods (Part 4) ---
    /**
     * Record a visitor in the attraction's service history.
     * @param visitor Visitor who was served
     */
    public void addVisitorToHistory(Visitor visitor) {
        visitHistory.add(visitor);
        System.out.println("Recorded visitor " + visitor.getName() + " in history of " + name);
    }

    /**
     * Check if a visitor appears in the history.
     * @param visitor Visitor to check
     * @return true if visitor is found in history
     */
    public boolean isVisitorInHistory(Visitor visitor) {
        boolean found = visitHistory.contains(visitor);
        System.out.println("Checked history of " + name + " for visitor " + visitor.getName()
                + ": " + (found ? "found" : "not found"));
        return found;
    }

    /**
     * Get the total number of visitor entries in the history.
     * @return Total seats served count
     */
    public int getHistoryCount() {
        return visitHistory.size();
    }

    /**
     * Display the history in the order the visitors were served.
     */
    public void displayHistory() {
        System.out.println("=== Visit history of " + name + " (" + visitHistory.size() + " seats served, in order) ===");
        for (Visitor v : visitHistory) {
            System.out.println("  " + v);
        }
    }

    /**
     * Display history sorted by visitor age (natural ordering).
     */
    public void displayHistoryByAge() {
        List<Visitor> sorted = new ArrayList<>(visitHistory);
        sorted.sort(null); // uses Comparable natural ordering
        System.out.println("=== Visit history of " + name + " (sorted by age) ===");
        for (Visitor v : sorted) {
            System.out.println("  " + v);
        }
    }

    /**
     * Display history sorted by name, then by ID for ties.
     */
    public void displayHistoryByNameAndId() {
        List<Visitor> sorted = new ArrayList<>(visitHistory);
        sorted.sort((v1, v2) -> {
            int nameCompare = v1.getName().compareTo(v2.getName());
            if (nameCompare != 0) {
                return nameCompare;
            }
            return Integer.compare(v1.getId(), v2.getId());
        });
        System.out.println("=== Visit history of " + name + " (sorted by name + ID) ===");
        for (Visitor v : sorted) {
            System.out.println("  " + v);
        }
    }

    /**
     * Abstract method: run one operation cycle.
     * Implemented differently by Ride and Show.
     */
    public abstract void runCycle();

    // Getters and setters
    /**
     * Returns the unique identifier used to look this attraction up in the park.
     * @return The attraction id
     */
    public String getAttractionId() {
        return attractionId;
    }

    /**
     * Returns the display name of this attraction.
     * @return The attraction name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns how many visitors one cycle can take.
     * @return Capacity per cycle
     */
    public int getMaxVisitorsPerCycle() {
        return maxVisitorsPerCycle;
    }

    /**
     * Returns the staff member currently operating this attraction.
     * @return The operator, or null when nobody is assigned
     */
    public Staff getOperator() {
        return operator;
    }

    /**
     * Returns how many cycles this attraction has run during the day.
     * @return The cycle counter
     */
    public int getCycleCount() {
        return cycleCount;
    }

    /**
     * Adds one to the cycle counter. Called by the subclass after a successful cycle.
     */
    protected void incrementCycleCount() {
        this.cycleCount++;
    }

    /**
     * Restores the cycle counter when a saved park is loaded from file.
     * @param count The number of cycles the attraction had already run
     */
    protected void setCycleCount(int count) {
        this.cycleCount = count;
    }

    /**
     * Read-only view of the waiting line, so callers cannot add or remove
     * visitors behind the attraction's back.
     * @return Unmodifiable view of the waiting line
     */
    public Collection<Visitor> getWaitingLine() {
        return Collections.unmodifiableCollection(waitingLine);
    }

    /**
     * Read-only view of the visit history.
     * @return Unmodifiable view of the visit history
     */
    public List<Visitor> getVisitHistory() {
        return Collections.unmodifiableList(visitHistory);
    }

    @Override
    public String toString() {
        return "Attraction [ID: " + attractionId + ", Name: " + name +
                ", Capacity per cycle: " + maxVisitorsPerCycle +
                ", Cycles run: " + cycleCount + "]";
    }
}
