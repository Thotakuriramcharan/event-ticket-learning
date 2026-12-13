import java.util.*;

public class SeatSelectionDemo {
    static List<String> normalize(List<String> labels) {
        if (labels == null || labels.isEmpty() || labels.size() > 8) {
            throw new IllegalArgumentException("Choose 1 to 8 seats");
        }

        Set<String> distinct = new TreeSet<>();

        for (String label : labels) {
            if (label == null || label.isBlank()) {
                throw new IllegalArgumentException("Invalid seat label");
            }

            String normalized = label.strip().toUpperCase(Locale.ROOT);

            if (!distinct.add(normalized)) {
                throw new IllegalArgumentException("Duplicate seat labels");
            }
        }

        return List.copyOf(distinct);
    }

    static List<DemoSeat> resolveSeats(
            Map<String, DemoSeat> inventory,
            List<String> labels) {

        List<DemoSeat> selected = new ArrayList<>();

        for (String label : normalize(labels)) {
            DemoSeat seat = inventory.get(label);

            if (seat == null) {
                throw new IllegalArgumentException("Unknown seat: " + label);
            }

            if (seat.status() != DemoStatus.AVAILABLE) {
                throw new IllegalStateException("Seat unavailable: " + label);
            }

            selected.add(seat);
        }

        return selected;
    }

    static void reserveSeats(
            Map<String, DemoSeat> inventory,
            List<String> labels,
            String customerId) {

        if (customerId == null || customerId.isBlank()) {
            throw new IllegalArgumentException("Invalid customer ID");
        }

        List<DemoSeat> selected = resolveSeats(inventory, labels);

        for (DemoSeat seat : selected) {
            seat.reserve(customerId);
        }
    }

    public static void main(String[] args) {
        Map<String, DemoSeat> inventory = new HashMap<>();

        inventory.put("A1", new DemoSeat("A1"));
        inventory.put("A2", new DemoSeat("A2"));
        inventory.put("B2", new DemoSeat("B2"));

        List<String> requested = List.of(" b2 ", "a1");

        System.out.println(normalize(requested));

        reserveSeats(inventory, requested, "C101");

        for (String label : List.of("A1", "A2", "B2")) {
            DemoSeat seat = inventory.get(label);

            System.out.println(
                seat.label() + ": " +
                seat.status() + " - " +
                seat.owner()
            );
        }
    }
}