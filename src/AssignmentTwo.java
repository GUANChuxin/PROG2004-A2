import java.io.PrintWriter;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Entry point for the theme park simulation.
 * Each of the eight parts of the assessment is demonstrated in its own
 * labelled section of main, so the console output can be followed part by part.
 */
public class AssignmentTwo {

    public static void main(String[] args) {

        // ========== Part 1: Modelling the park's people ==========
        System.out.println("===== Part 1: Modelling the park's people =====");

        // Create staff members
        Staff staff1 = new Staff(101, "Alice Smith", 32, "Ride Operator");
        Staff staff2 = new Staff(102, "Bob Johnson", 28, "Maintenance Technician");
        System.out.println("Created staff:");
        System.out.println("  " + staff1);
        System.out.println("  " + staff2);

        // Create visitors
        Visitor v1 = new Visitor(201, "Charlie Brown", 25, "T001");
        Visitor v2 = new Visitor(202, "Diana Prince", 19, "T002");
        Visitor v3 = new Visitor(203, "Evan Williams", 35, "T003");
        Visitor v4 = new Visitor(204, "Fiona Davis", 22, "T004");

        System.out.println("\nCreated visitors (original order):");
        System.out.println("  " + v1);
        System.out.println("  " + v2);
        System.out.println("  " + v3);
        System.out.println("  " + v4);

        // Demonstrate ordering by age
        java.util.List<Visitor> visitorList = new java.util.ArrayList<>();
        visitorList.add(v1);
        visitorList.add(v2);
        visitorList.add(v3);
        visitorList.add(v4);
        java.util.Collections.sort(visitorList);

        System.out.println("\nVisitors sorted by age (youngest first):");
        for (Visitor v : visitorList) {
            System.out.println("  " + v);
        }

        // A second, shorter constructor gives a sensible default instead of forcing
        // every caller to invent a position or a ticket id just to build the object.
        System.out.println("\nObjects created with the convenience constructors:");
        Staff staff3 = new Staff(103, "Carla Mendes", 26);
        Visitor v5 = new Visitor(205, "Grace Lee", 30);
        System.out.println("  " + staff3 + "  <- position defaulted to General Staff");
        System.out.println("  " + v5 + "  <- ticket id derived from the visitor id");

        System.out.println();

        // ========== Part 2: Modelling the park's attractions ==========
        System.out.println("===== Part 2: Modelling the park's attractions =====");

        // Create attractions and facility
        Ride rollerCoaster = new Ride("R001", "Thunder Roller Coaster", 4);
        Show magicShow = new Show("S001", "Magic Spectacular", 6);
        Toilet mainToilet = new Toilet("F001", "Main Entrance Plaza");

        System.out.println("Created attractions and facility:");
        System.out.println("  " + rollerCoaster);
        System.out.println("  " + magicShow);
        System.out.println("  " + mainToilet);

        // Assign and remove operator
        System.out.println("\n--- Operator assignment test ---");
        rollerCoaster.assignOperator(staff1);
        magicShow.assignOperator(staff1);
        rollerCoaster.removeOperator();
        System.out.println("Ride operator after removal: "
                + (rollerCoaster.getOperator() == null ? "None" : rollerCoaster.getOperator().getName()));

        // Inspection test: the item is closed while the inspection runs
        System.out.println("\n--- Inspection test ---");
        Staff inspector = staff2;
        System.out.println("Inspecting ride:");
        inspector.performInspection(rollerCoaster);
        System.out.println("Ride inspection status: "
                + (rollerCoaster.isUnderInspection() ? "Under inspection" : "Open"));
        System.out.println("Last result: " + rollerCoaster.getInspectionResult());

        System.out.println("\nInspecting toilet:");
        inspector.performInspection(mainToilet);
        System.out.println("Toilet inspection status: "
                + (mainToilet.isUnderInspection() ? "Under inspection" : "Open"));
        System.out.println("Last result: " + mainToilet.getInspectionResult());

        System.out.println();

        // ========== Part 3: The waiting line ==========
        System.out.println("===== Part 3: The waiting line =====");

        // Reassign operator to the ride for testing
        rollerCoaster.assignOperator(staff1);

        // Add visitors to the waiting line
        System.out.println("\n--- Adding visitors to the ride queue ---");
        rollerCoaster.addVisitorToQueue(v1);
        rollerCoaster.addVisitorToQueue(v2);
        rollerCoaster.addVisitorToQueue(v3);
        rollerCoaster.addVisitorToQueue(v4);

        // Display the full waiting line
        System.out.println("\n--- Full waiting line ---");
        rollerCoaster.displayWaitingLine();

        // Serve the next visitor (remove from front)
        System.out.println("\n--- Serving the next visitor ---");
        Visitor served = rollerCoaster.pollNextVisitor();
        System.out.println("Served visitor: " + served.getName());

        // Display the line again to confirm order is preserved
        System.out.println("\n--- Waiting line after serving one visitor ---");
        rollerCoaster.displayWaitingLine();

        System.out.println();

        // ========== Part 4: The visit history ==========
        System.out.println("===== Part 4: The visit history =====");

        // Add visitors to the visit history manually for demonstration
        System.out.println("\n--- Recording visitors in history ---");
        magicShow.addVisitorToHistory(v1);
        magicShow.addVisitorToHistory(v3);
        magicShow.addVisitorToHistory(v2);
        magicShow.addVisitorToHistory(v4);
        magicShow.addVisitorToHistory(v1); // add the same visitor again: duplicates are allowed

        // Check if a visitor is in history
        System.out.println("\n--- Checking visitor presence ---");
        System.out.println("Is v1 (Charlie Brown) in history? " + magicShow.isVisitorInHistory(v1));
        Visitor testVisitor = new Visitor(999, "Unknown", 40, "T999");
        System.out.println("Is unknown visitor in history? " + magicShow.isVisitorInHistory(testVisitor));

        // Show total count
        System.out.println("\n--- History statistics ---");
        System.out.println("Total seats served (including repeats): " + magicShow.getHistoryCount());

        // Display the history in the order visitors were served
        System.out.println("\n--- History in the order visitors were served ---");
        magicShow.displayHistory();

        // Display history in two different orders
        System.out.println("\n--- History sorted by age ---");
        magicShow.displayHistoryByAge();

        System.out.println("\n--- History sorted by name + ID ---");
        magicShow.displayHistoryByNameAndId();

        System.out.println();

        // ========== Part 5: Operating an attraction ==========
        System.out.println("===== Part 5: Operating an attraction =====");

        // --- Test 1: Ride normal operation ---
        System.out.println("\n--- Test 1: Ride normal cycle operation ---");
        System.out.println("Before cycle - Waiting line size: " + rollerCoaster.getWaitingLine().size()
                + ", History count: " + rollerCoaster.getHistoryCount()
                + ", Cycles run: " + rollerCoaster.getCycleCount());
        rollerCoaster.runCycle();
        System.out.println("After cycle - Waiting line size: " + rollerCoaster.getWaitingLine().size()
                + ", History count: " + rollerCoaster.getHistoryCount()
                + ", Cycles run: " + rollerCoaster.getCycleCount());

        // Run again to serve remaining visitors
        System.out.println("\n--- Running a second ride cycle ---");
        rollerCoaster.runCycle();

        // --- Test 2: Ride refuses to run when queue is empty ---
        System.out.println("\n--- Test 2: Ride with empty queue ---");
        rollerCoaster.runCycle();

        // --- Test 3: Ride refuses to run during inspection ---
        System.out.println("\n--- Test 3: Ride under inspection ---");
        rollerCoaster.startInspection();
        rollerCoaster.runCycle();
        rollerCoaster.endInspection("Passed - safe to operate");

        // --- Test 4: Show runs even with empty queue ---
        System.out.println("\n--- Test 4: Show with empty queue (empty house) ---");
        magicShow.assignOperator(staff1);
        System.out.println("Before show - Cycles run: " + magicShow.getCycleCount());
        magicShow.runCycle();
        System.out.println("After show - Cycles run: " + magicShow.getCycleCount()
                + ", History count: " + magicShow.getHistoryCount());

        // --- Test 5: Show with visitors waiting ---
        System.out.println("\n--- Test 5: Show with visitors in queue ---");
        magicShow.addVisitorToQueue(v2);
        magicShow.addVisitorToQueue(v3);
        magicShow.runCycle();

        System.out.println();

        // ========== Part 6: Managing the park ==========
        System.out.println("===== Part 6: Managing the park =====");

        // Create theme park and register attractions
        ThemePark park = new ThemePark();
        park.addAttraction(rollerCoaster);
        park.addAttraction(magicShow);

        // Add a second ride for more variety
        Ride ferrisWheel = new Ride("R002", "Giant Ferris Wheel", 3);
        ferrisWheel.assignOperator(staff2);
        ferrisWheel.addVisitorToQueue(v1);
        ferrisWheel.addVisitorToQueue(v2);
        ferrisWheel.runCycle();
        park.addAttraction(ferrisWheel);

        // Look up attraction by ID
        System.out.println("\n--- Lookup by ID ---");
        park.getAttractionById("R001");
        park.getAttractionById("S001");
        park.getAttractionById("X999"); // test non-existent ID

        // Report per-attraction visitor counts
        System.out.println("\n--- Per-attraction statistics ---");
        park.printAttractionVisitorCounts();

        // Report distinct visitors across the whole park
        System.out.println("\n--- Park-wide statistics ---");
        int distinctVisitors = park.getDistinctVisitorCount();
        System.out.println("Total distinct visitors across the park: " + distinctVisitors);
        System.out.println("(The same visitor visiting several attractions counts only once)");

        System.out.println();

        // ========== Part 7: Backing up and restoring the park ==========
        System.out.println("===== Part 7: Backing up and restoring the park =====");

        String saveFileName = "park_backup.txt";

        // Put visitors back into the waiting lines so the backup also holds non-empty queues
        rollerCoaster.assignOperator(staff1);
        rollerCoaster.addVisitorToQueue(v2);
        rollerCoaster.addVisitorToQueue(v3);
        magicShow.addVisitorToQueue(v4);

        System.out.println("\n--- Park state before saving ---");
        park.printAttractionVisitorCounts();
        System.out.println("Thunder Roller Coaster waiting line: "
                + rollerCoaster.getWaitingLine().size() + " visitors");

        // Save the current park state
        System.out.println("\n--- Saving park data ---");
        park.saveToFile(saveFileName);

        // Load data into a brand new park object
        System.out.println("\n--- Loading park data from file ---");
        ThemePark restoredPark = ThemePark.loadFromFile(saveFileName);

        // Verify the restored data matches
        System.out.println("\n--- Verifying restored data ---");
        System.out.println("Restored attractions count: " + restoredPark.getAttractions().size());
        restoredPark.printAttractionVisitorCounts();

        Attraction restoredRide = restoredPark.getAttractionById("R001");
        if (restoredRide != null) {
            System.out.println("\nRestored ride details:");
            System.out.println("  Name: " + restoredRide.getName());
            System.out.println("  Cycles run: " + restoredRide.getCycleCount());
            System.out.println("  Waiting line size: " + restoredRide.getWaitingLine().size());
            System.out.println("  History count: " + restoredRide.getHistoryCount());
            System.out.println("  Has operator: "
                    + (restoredRide.getOperator() != null ? "Yes" : "No"));
            System.out.println("  Restored waiting line, in order:");
            for (Visitor v : restoredRide.getWaitingLine()) {
                System.out.println("    " + v);
            }
        }

        // The restored park must behave like a working park, not just hold data
        System.out.println("\n--- Running a cycle in the restored park ---");
        if (restoredRide != null) {
            restoredRide.runCycle();
        }

        // Test error handling: try to load a non-existent file
        System.out.println("\n--- Error handling test: missing file ---");
        ThemePark badLoad = ThemePark.loadFromFile("nonexistent_file.txt");
        System.out.println("Attractions in failed load: " + badLoad.getAttractions().size());

        // Test error handling: one corrupted line must not cost the rest of the data
        System.out.println("\n--- Error handling test: corrupted line in file ---");
        String corruptFileName = "park_backup_corrupt.txt";
        try (PrintWriter writer = new PrintWriter(corruptFileName)) {
            writer.println("RIDE,R009,Survivor Ride,2,0,null,null,0,null");
            writer.println("QUEUE");
            writer.println("V,301,Broken Age,not-a-number,CT301"); // malformed: age is not a number
            writer.println("V,302,Survives Fine,30,CT302");        // this line must still load
            writer.println("HISTORY");
            writer.println("V,303,History Person,41,CT303");
        } catch (java.io.IOException e) {
            System.out.println("Could not create the corrupt test file: " + e.getMessage());
        }
        ThemePark recoveredPark = ThemePark.loadFromFile(corruptFileName);
        System.out.println("Attractions recovered from the corrupted file: "
                + recoveredPark.getAttractions().size());
        recoveredPark.printAttractionVisitorCounts();
        Attraction survivor = recoveredPark.getAttractionById("R009");
        if (survivor != null) {
            System.out.println("Survivor Ride waiting line: " + survivor.getWaitingLine().size()
                    + " visitor(s), history: " + survivor.getHistoryCount());
        }

        System.out.println();

        // ========== Part 8: Running the park concurrently ==========
        System.out.println("===== Part 8: Running the park concurrently =====");

        // Prepare attractions with full queues for the concurrent test
        Ride concurrentRide = new Ride("R003", "Bumper Cars", 2);
        Show concurrentShow = new Show("S002", "Fireworks Show", 3);
        concurrentRide.assignOperator(staff1);
        concurrentShow.assignOperator(staff2);

        // Add plenty of visitors to both attractions
        for (int i = 301; i <= 310; i++) {
            concurrentRide.addVisitorToQueue(new Visitor(i, "Rider" + i, 18 + (i % 20), "CT" + i));
            concurrentShow.addVisitorToQueue(new Visitor(i + 100, "Viewer" + i, 20 + (i % 15), "ST" + i));
        }

        // Thread-safe park-wide total counter
        AtomicInteger totalServed = new AtomicInteger(0);

        // Create a thread pool with two worker threads
        ExecutorService executor = Executors.newFixedThreadPool(2);

        System.out.println("\n--- Starting concurrent attraction operation ---");

        // Submit the ride task to the pool
        executor.submit(() -> {
            for (int i = 0; i < 5; i++) {
                int before = concurrentRide.getHistoryCount();
                concurrentRide.runCycle();
                int servedThisCycle = concurrentRide.getHistoryCount() - before;
                totalServed.addAndGet(servedThisCycle);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            System.out.println("Concurrent ride finished all cycles.");
        });

        // Submit the show task to the pool
        executor.submit(() -> {
            for (int i = 0; i < 5; i++) {
                int before = concurrentShow.getHistoryCount();
                concurrentShow.runCycle();
                int servedThisCycle = concurrentShow.getHistoryCount() - before;
                totalServed.addAndGet(servedThisCycle);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            System.out.println("Concurrent show finished all cycles.");
        });

        // Shut down the pool and wait for all tasks to finish
        executor.shutdown();
        try {
            executor.awaitTermination(1, TimeUnit.MINUTES);
        } catch (InterruptedException e) {
            System.out.println("Concurrent operation was interrupted.");
        }

        // Print the final result
        System.out.println("\n--- All concurrent operations finished ---");
        System.out.println("Final park-wide total visitors served: " + totalServed.get());
        System.out.println("Ride history count: " + concurrentRide.getHistoryCount());
        System.out.println("Show history count: " + concurrentShow.getHistoryCount());

        System.out.println("\n===== End of Assignment 2 Demo =====");
    }
}