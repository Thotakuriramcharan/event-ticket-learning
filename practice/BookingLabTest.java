import java.util.*;

public class BookingLabTest {
    static int passed = 0;

    static void check(boolean condition, String name) {
        if (!condition) {
            throw new AssertionError("FAIL: " + name);
        }

        passed++;
        System.out.println("PASS: " + name);
    }

    static void expectException(
            Class<? extends RuntimeException> expected,
            Runnable action,
            String name) {

        try {
            action.run();
        } catch (RuntimeException e) {
            check(expected.isInstance(e), name);
            return;
        }

        throw new AssertionError("Expected exception: " + name);
    }

    public static void main(String[] args) {
        BookingLab lab = new BookingLab();

        UUID first = lab.reserve(List.of("A1"));

        check(first != null, "Valid reservation");

        expectException(
            IllegalStateException.class,
            () -> lab.reserve(List.of("A1")),
            "Already reserved seat"
        );

        expectException(
            IllegalStateException.class,
            () -> lab.reserve(List.of("A1", "A2")),
            "Partially unavailable selection"
        );

        UUID second = lab.reserve(List.of("A2"));

        check(second != null, "Failed request preserves A2");

        lab.cancel(first);

        UUID third = lab.reserve(List.of("A1"));

        check(third != null, "Cancelled seat can be reserved again");

        lab.cancel(second);
        lab.cancel(third);

        expectException(
            IllegalStateException.class,
            () -> lab.reserve(List.of("A1", "A1")),
            "Duplicate seats"
        );

        expectException(
            IllegalStateException.class,
            () -> lab.reserve(List.of()),
            "Empty selection"
        );

        expectException(
            IllegalStateException.class,
            () -> lab.reserve(List.of("Z9")),
            "Unknown seat"
        );

        expectException(
            IllegalArgumentException.class,
            () -> lab.cancel(UUID.randomUUID()),
            "Unknown booking"
        );

        expectException(
            IllegalArgumentException.class,
            () -> lab.cancel(third),
            "Repeated cancellation"
        );

        BookingLab morning = new BookingLab();
        BookingLab evening = new BookingLab();

        UUID morningBooking = morning.reserve(List.of("A1"));
        UUID eveningBooking = evening.reserve(List.of("A1"));

        check(
            morningBooking != null
                && eveningBooking != null
                && !morningBooking.equals(eveningBooking),
            "Independent event inventories"
        );

        System.out.println("Tests passed: " + passed + "/11");
    }
}