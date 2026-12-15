import java.math.BigDecimal;
import java.time.*;
import java.util.*;

public class ValueRulesTest {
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
        BigDecimal price = new BigDecimal("250.00");

        check(
            ValueDemo.calculateTotal(price, 3)
                .equals(new BigDecimal("750.00")),
            "Exact price calculation"
        );

        check(
            ValueDemo.calculateTotal(new BigDecimal("0.10"), 3)
                .equals(new BigDecimal("0.30")),
            "Decimal precision"
        );

        expectException(
            IllegalArgumentException.class,
            () -> ValueDemo.calculateTotal(
                new BigDecimal("-250.00"), 3),
            "Negative ticket price"
        );

        expectException(
            IllegalArgumentException.class,
            () -> ValueDemo.calculateTotal(price, 9),
            "Invalid seat count"
        );

        Clock clock = Clock.fixed(
            Instant.parse("2030-01-01T10:00:00Z"),
            ZoneOffset.UTC
        );

        Instant now = clock.instant();

        check(
            ValueDemo.calculateExpiry(
                now, now.plusSeconds(60), 300
            ).equals(now.plusSeconds(60)),
            "Expiry capped at event start"
        );

        check(
            ValueDemo.calculateExpiry(
                now, now.plusSeconds(600), 300
            ).equals(now.plusSeconds(300)),
            "Full hold duration"
        );

        expectException(
            IllegalArgumentException.class,
            () -> ValueDemo.calculateExpiry(now, now, 300),
            "Event already started"
        );

        expectException(
            IllegalArgumentException.class,
            () -> ValueDemo.calculateExpiry(
                now, now.plusSeconds(600), 0),
            "Invalid hold duration"
        );

        Instant expiry = now.plusSeconds(300);

        check(
            !ValueDemo.isExpired(
                expiry.minusSeconds(1), expiry),
            "Before expiry"
        );

        check(
            ValueDemo.isExpired(expiry, expiry),
            "Exactly at expiry"
        );

        check(
            ValueDemo.isExpired(
                expiry.plusSeconds(1), expiry),
            "After expiry"
        );

        List<String> labels = new ArrayList<>(
            List.of("A1", "B2")
        );

        ReservationRequest request =
            new ReservationRequest("C101", labels);

        labels.add("A3");

        check(
            request.seatLabels().equals(List.of("A1", "B2")),
            "Defensive copying"
        );

        expectException(
            UnsupportedOperationException.class,
            () -> request.seatLabels().add("A4"),
            "Unmodifiable request list"
        );

        expectException(
            IllegalArgumentException.class,
            () -> new ReservationRequest(
                "C101", List.of("A1", "a1")),
            "Duplicate seat labels"
        );

        expectException(
            IllegalArgumentException.class,
            () -> new ReservationRequest("C101", List.of()),
            "Empty seat selection"
        );

        expectException(
            IllegalArgumentException.class,
            () -> new ReservationRequest("", List.of("A1")),
            "Invalid customer ID"
        );

        check(
            ReservationRequestDemo.findSeat(
                request.seatLabels(), "A1"
            ).equals(Optional.of("A1"))
            &&
            ReservationRequestDemo.findSeat(
                request.seatLabels(), "Z9"
            ).isEmpty(),
            "Optional search"
        );

        System.out.println("Tests passed: " + passed + "/17");
    }
}