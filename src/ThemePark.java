import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Manages all attractions in the theme park.
 * Provides fast lookup by ID and park-wide visitor statistics.
 */
public class ThemePark {
    private Map<String, Attraction> attractions;

    /**
     * Constructor: initializes an empty park.
     */
    public ThemePark() {
        attractions = new HashMap<>();
    }

    /**
     * Register a new attraction in the park.
     * @param attraction Attraction to add
     */
    public void addAttraction(Attraction attraction) {
        attractions.put(attraction.getAttractionId(), attraction);
        System.out.println("Registered attraction: " + attraction.getName()
                + " (ID: " + attraction.getAttractionId() + ")");
    }

    /**
     * Find an attraction by its unique ID.
     * @param id Attraction identifier
     * @return The matching attraction, or null if not found
     */
    public Attraction getAttractionById(String id) {
        Attraction found = attractions.get(id);
        if (found != null) {
            System.out.println("Found attraction by ID " + id + ": " + found.getName());
        } else {
            System.out.println("No attraction found with ID: " + id);
        }
        return found;
    }

    /**
     * Print the number of seats served for every registered attraction.
     */
    public void printAttractionVisitorCounts() {
        System.out.println("=== Visitor count per attraction ===");
        for (Attraction a : attractions.values()) {
            int served = a.getHistoryCount();
            System.out.println("  " + a.getName() + ": " + served
                    + (served == 1 ? " seat served" : " seats served"));
        }
    }

    /**
     * Calculate the number of distinct visitors across all attractions.
     * A visitor who visits multiple attractions is counted only once.
     * @return Count of unique visitors in the park
     */
    public int getDistinctVisitorCount() {
        Set<Visitor> uniqueVisitors = new HashSet<>();
        for (Attraction a : attractions.values()) {
            uniqueVisitors.addAll(a.getVisitHistory());
        }
        return uniqueVisitors.size();
    }
    /**
     * Save all park data to a text file.
     * Includes attractions, operators, waiting lines and visit histories.
     * @param filePath Path of the output file
     */
    public void saveToFile(String filePath) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (Attraction a : attractions.values()) {
                String type = a instanceof Ride ? "RIDE" : "SHOW";
                
                String operatorData = "null,null,0,null";
                if (a.getOperator() != null) {
                    Staff op = a.getOperator();
                    operatorData = op.getId() + "," + op.getName() + "," + op.getAge() + "," + op.getPosition();
                }

                writer.write(type + "," + a.getAttractionId() + "," + a.getName() + ","
                        + a.getMaxVisitorsPerCycle() + "," + a.getCycleCount() + "," + operatorData);
                writer.newLine();

                writer.write("QUEUE");
                writer.newLine();
                for (Visitor v : a.getWaitingLine()) {
                    writer.write("V," + v.getId() + "," + v.getName() + "," + v.getAge() + "," + v.getTicketId());
                    writer.newLine();
                }

                writer.write("HISTORY");
                writer.newLine();
                for (Visitor v : a.getVisitHistory()) {
                    writer.write("V," + v.getId() + "," + v.getName() + "," + v.getAge() + "," + v.getTicketId());
                    writer.newLine();
                }
            }
            System.out.println("Park data successfully saved to: " + filePath);
        } catch (IOException e) {
            System.out.println("Error saving park data: " + e.getMessage());
        }
    }

    /**
     * Load park data from a text file and restore it into a new ThemePark object.
     * Gracefully handles missing files and malformed lines.
     * @param filePath Path of the input file
     * @return Restored ThemePark instance
     */
    public static ThemePark loadFromFile(String filePath) {
        ThemePark loadedPark = new ThemePark();
        Attraction currentAttraction = null;
        String currentSection = "";

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 0) continue;

                try {
                    switch (parts[0]) {
                        case "RIDE":
                            Ride ride = new Ride(parts[1], parts[2], Integer.parseInt(parts[3]));
                            ride.setCycleCount(Integer.parseInt(parts[4]));
                            if (!parts[5].equals("null")) {
                                Staff op = new Staff(
                                        Integer.parseInt(parts[5]),
                                        parts[6],
                                        Integer.parseInt(parts[7]),
                                        parts[8]
                                );
                                ride.assignOperator(op);
                            }
                            loadedPark.addAttraction(ride);
                            currentAttraction = ride;
                            break;

                        case "SHOW":
                            Show show = new Show(parts[1], parts[2], Integer.parseInt(parts[3]));
                            show.setCycleCount(Integer.parseInt(parts[4]));
                            if (!parts[5].equals("null")) {
                                Staff op = new Staff(
                                        Integer.parseInt(parts[5]),
                                        parts[6],
                                        Integer.parseInt(parts[7]),
                                        parts[8]
                                );
                                show.assignOperator(op);
                            }
                            loadedPark.addAttraction(show);
                            currentAttraction = show;
                            break;

                        case "QUEUE":
                            currentSection = "QUEUE";
                            break;

                        case "HISTORY":
                            currentSection = "HISTORY";
                            break;

                        case "V":
                            Visitor visitor = new Visitor(
                                    Integer.parseInt(parts[1]),
                                    parts[2],
                                    Integer.parseInt(parts[3]),
                                    parts[4]
                            );
                            if ("QUEUE".equals(currentSection) && currentAttraction != null) {
                                currentAttraction.addVisitorToQueue(visitor);
                            } else if ("HISTORY".equals(currentSection) && currentAttraction != null) {
                                currentAttraction.addVisitorToHistory(visitor);
                            }
                            break;

                        default:
                            System.out.println("Skipping unrecognized line: " + line);
                    }
                } catch (Exception e) {
                    System.out.println("Skipping malformed data line: " + line);
                }
            }
            System.out.println("Park data successfully loaded from: " + filePath);
        } catch (FileNotFoundException e) {
            System.out.println("Load failed: File not found at " + filePath);
        } catch (IOException e) {
            System.out.println("Load failed: IO error - " + e.getMessage());
        }

        return loadedPark;
    }

    /**
     * Returns all registered attractions keyed by their id.
     * @return The map of attractions in this park
     */
    public Map<String, Attraction> getAttractions() {
        return attractions;
    }
}
