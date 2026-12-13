import java.util.*;

public class SeatSelectionTest {

    static int passed = 0;

    static Map<String, DemoSeat> createInventory() {
        Map<String, DemoSeat> inventory = new HashMap<>();

        inventory.put("A1", new DemoSeat("A1"));
        inventory.put("A2", new DemoSeat("A2"));
        inventory.put("B2", new DemoSeat("B2"));

        return inventory;
    }

    static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    static void pass(String name) {
        passed++;
        System.out.println("PASS: " + name);
    }

    static void testValidSelection() {
        Map<String, DemoSeat> inventory = createInventory();

        SeatSelectionDemo.reserveSeats(
            inventory, List.of(" b2 ", "a1"), "C101"
        );

        check(inventory.get("A1").status() == DemoStatus.RESERVED,
              "A1 should be reserved");

        check(inventory.get("B2").status() == DemoStatus.RESERVED,
              "B2 should be reserved");

        check(inventory.get("A2").status() == DemoStatus.AVAILABLE,
              "A2 should remain available");

        check("C101".equals(inventory.get("A1").owner()),
              "Incorrect owner");

        check("C101".equals(inventory.get("B2").owner()),
              "Incorrect owner");

        pass("Valid selection");
    }

    static void testRejected(String name, List<String> labels,
                             String customerId, String expectedMessage) {

        Map<String, DemoSeat> inventory = createInventory();
        boolean rejected = false;

        try {
            SeatSelectionDemo.reserveSeats(
                inventory, labels, customerId
            );
        } catch (IllegalArgumentException e) {
            check(expectedMessage.equals(e.getMessage()),
                  "Unexpected exception message");

            rejected = true;
        }

        check(rejected, "Invalid request was accepted");

        for (DemoSeat seat : inventory.values()) {
            check(seat.status() == DemoStatus.AVAILABLE,
                  "Unexpected reservation");

            check(seat.owner() == null,
                  "Unexpected seat owner");
        }

        pass(name);
    }

    static void testUnavailableSeat() {
        Map<String, DemoSeat> inventory = createInventory();

        inventory.get("B2").reserve("C102");

        boolean rejected = false;

        try {
            SeatSelectionDemo.reserveSeats(
                inventory, List.of("A1", "B2"), "C101"
            );
        } catch (IllegalStateException e) {
            check("Seat unavailable: B2".equals(e.getMessage()),
                  "Unexpected exception message");

            rejected = true;
        }

        check(rejected, "Unavailable seat was accepted");

        check(inventory.get("A1").status() == DemoStatus.AVAILABLE,
              "Partial reservation occurred");

        check(inventory.get("A2").status() == DemoStatus.AVAILABLE,
              "Unexpected reservation");

        check(inventory.get("B2").status() == DemoStatus.RESERVED,
              "Original reservation changed");

        check("C102".equals(inventory.get("B2").owner()),
              "Original owner changed");

        pass("Already reserved seat");
    }

    public static void main(String[] args) {
        testValidSelection();

        testRejected("Duplicate seats",
            List.of("A1", "A1"), "C101",
            "Duplicate seat labels");

        testRejected("Normalized duplicate",
            List.of("A1", "a1"), "C101",
            "Duplicate seat labels");

        testRejected("Unknown seat",
            List.of("A1", "Z9"), "C101",
            "Unknown seat: Z9");

        testUnavailableSeat();

        testRejected("Empty selection",
            List.of(), "C101",
            "Choose 1 to 8 seats");

        testRejected("Too many seats",
            List.of("A1", "A2", "A3", "A4", "A5",
                    "A6", "A7", "A8", "A9"), "C101",
            "Choose 1 to 8 seats");

        testRejected("Blank seat label",
            List.of(" "), "C101",
            "Invalid seat label");

        testRejected("Invalid customer ID",
            List.of("A1"), "",
            "Invalid customer ID");

        System.out.println("Tests passed: " + passed + "/9");
    }
}