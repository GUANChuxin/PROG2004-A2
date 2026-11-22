/**
 * Interface for objects that can be inspected by staff.
 * Any inspectable item can be closed during inspection and record a result.
 */
public interface Inspectable {
    /**
     * Start the inspection: close the item for use.
     */
    void startInspection();

    /**
     * End the inspection and record the result.
     * @param result Outcome of the inspection (e.g. "Passed", "Failed")
     */
    void endInspection(String result);

    /**
     * Check if the item is currently under inspection.
     * @return true if inspection is in progress
     */
    boolean isUnderInspection();

    /**
     * Get the most recent inspection result.
     * @return Inspection result string
     */
    String getInspectionResult();
}
