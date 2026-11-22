/**
 * A park facility: public toilet.
 * Not an attraction, but can be inspected by staff.
 */
public class Toilet implements Inspectable {
    private String facilityId;
    private String location;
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

    public String getFacilityId() {
        return facilityId;
    }

    public String getLocation() {
        return location;
    }

    @Override
    public String toString() {
        return "Toilet [ID: " + facilityId + ", Location: " + location +
                ", Status: " + (underInspection ? "Closed for inspection" : "Open") + "]";
    }
}
