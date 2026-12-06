/**
 * A show-type attraction (e.g. live performance).
 * Runs every cycle regardless of whether visitors are waiting.
 * Cannot be inspected.
 */
public class Show extends Attraction {

    /**
     * Constructor for Show.
     * @param attractionId Unique show ID
     * @param name Show name
     * @param maxVisitorsPerCycle Maximum audience per performance
     */
    public Show(String attractionId, String name, int maxVisitorsPerCycle) {
        super(attractionId, name, maxVisitorsPerCycle);
    }

    /**
     * Run one show cycle: runs as long as there is an operator.
     * Runs even if no visitors are waiting (empty house performance).
     */
    @Override
    public void runCycle() {
        if (getOperator() == null) {
            System.out.println("Cannot run show " + getName() + ": No operator assigned.");
            return;
        }

        System.out.println("--- Running cycle for Show: " + getName() + " ---");
        int served = 0;
        while (served < getMaxVisitorsPerCycle() && !getWaitingLine().isEmpty()) {
            Visitor v = pollNextVisitor();
            addVisitorToHistory(v);
            served++;
        }
        incrementCycleCount();
        System.out.println("Show cycle completed. Admitted " + served
                + (served == 1 ? " visitor." : " visitors.")
                + " Total cycles: " + getCycleCount());
    }
}
