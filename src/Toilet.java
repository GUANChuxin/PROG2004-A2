/**
 * A park facility: public toilet.
 * Not an attraction, but can be inspected by staff.
 */
public class Toilet implements Inspectable {
    private final String facilityId;
    private final String location;
    private boolean underInspection;
    private String inspectionResult;

    /**
     * Constructor for Toilet.
     * @param facilityId Unique facility ID
     * @param location Location description (e.g. "Near Main Entrance")
     */
    public Toilet(String facilityId, String location) {
        this.facilityId = facilityId;
        this.location = location;
        this.underInspection = false;
        this.inspectionResult = "No inspection performed yet";
    }

    @Override
    public void startInspection() {
        underInspection = true;
        System.out.println("Toilet at " + location + " is now CLOSED for cleaning inspection.");
    }

    @Override
    public void endInspection(String result) {
        underInspection = false;
        inspectionResult = result;
        System.out.println("Toilet at " + location + " inspection finished. Result: " + result);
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
     * Returns the unique identifier of this facility.
     * @return The facility id
     */
    public String getFacilityId() {
        return facilityId;
    }

    /**
     * Returns where this facility is located in the park.
     * @return The location description
     */
    public String getLocation() {
        return location;
    }

    /**
     * Returns a readable description including the current open or closed state.
     * @return Formatted string with all facility details
     */
    @Override
    public String toString() {
        return "Toilet [ID: " + facilityId + ", Location: " + location +
                ", Status: " + (underInspection ? "Closed for inspection" : "Open") + "]";
    }
}
