/**
 * A ride-type attraction (e.g. roller coaster, merry-go-round).
 * Only runs when there are visitors waiting and is not under inspection.
 * Can be inspected by staff.
 */
public class Ride extends Attraction implements Inspectable {
    private boolean underInspection;
    private String inspectionResult;

    /**
     * Constructor for Ride.
     * @param attractionId Unique ride ID
     * @param name Ride name
     * @param maxVisitorsPerCycle Maximum riders per cycle
     */
    public Ride(String attractionId, String name, int maxVisitorsPerCycle) {
        super(attractionId, name, maxVisitorsPerCycle);
        this.underInspection = false;
        this.inspectionResult = "No inspection performed yet";
    }

    @Override
    public void startInspection() {
        underInspection = true;
        System.out.println("Ride " + getName() + " is now CLOSED for safety inspection.");
    }

    @Override
    public void endInspection(String result) {
        underInspection = false;
        inspectionResult = result;
        System.out.println("Ride " + getName() + " inspection finished. Result: " + result);
    }

    @Override
    public boolean isUnderInspection() {
        return underInspection;
    }

    @Override
    public String getInspectionResult() {
        return inspectionResult;
    }

    /**
     * Run one cycle: only if operator exists, line is not empty, and not under inspection.
     */
    @Override
    public void runCycle() {
        if (getOperator() == null) {
            System.out.println("Cannot run ride " + getName() + ": No operator assigned.");
            return;
        }
        if (underInspection) {
            System.out.println("Cannot run ride " + getName() + ": Closed for inspection.");
            return;
        }
        if (getWaitingLine().isEmpty()) {
            System.out.println("Cannot run ride " + getName() + ": No visitors waiting in line.");
            return;
        }

        System.out.println("--- Running cycle for Ride: " + getName() + " ---");
        int served = 0;
        while (served < getMaxVisitorsPerCycle() && !getWaitingLine().isEmpty()) {
            Visitor v = pollNextVisitor();
            addVisitorToHistory(v);
            served++;
        }
        incrementCycleCount();
        System.out.println("Cycle completed. Served " + served
                + (served == 1 ? " visitor." : " visitors.")
                + " Total cycles: " + getCycleCount());
    }
}
