import java.util.*;

record ReservationRequest(
    String customerId,
    List<String> seatLabels
) {
    ReservationRequest {
        if (customerId == null || customerId.isBlank()) {
            throw new IllegalArgumentException("Invalid customer ID");
        }

        seatLabels = SeatSelectionDemo.normalize(seatLabels);
    }
}

public class ReservationRequestDemo {

    static Optional<String> findSeat(
            List<String> labels, String target) {

        return labels.stream()
            .filter(s -> s.equals(target))
            .findFirst();
    }

    public static void main(String[] args) {
        List<String> labels = new ArrayList<>();

        labels.add(" b2 ");
        labels.add("a1");

        ReservationRequest request =
            new ReservationRequest("C101", labels);

        labels.add("A3");

        System.out.println("Original list: " + labels);
        System.out.println("Request seats: " + request.seatLabels());

        List<String> rowA = request.seatLabels().stream()
            .filter(s -> s.startsWith("A"))
            .toList();

        System.out.println("Row A seats: " + rowA);

        System.out.println(
            findSeat(request.seatLabels(), "A1")
                .orElse("Not found")
        );

        System.out.println(
            findSeat(request.seatLabels(), "Z9")
                .orElse("Not found")
        );
    }
}