import java.math.BigDecimal;
import java.time.*;

public class ValueDemo {
    static BigDecimal calculateTotal(BigDecimal price, int seatCount) {
        if (price == null || price.signum() < 0) {
            throw new IllegalArgumentException("Invalid price");
        }

        if (seatCount < 1 || seatCount > 8) {
            throw new IllegalArgumentException("Choose 1 to 8 seats");
        }

        return price.multiply(BigDecimal.valueOf(seatCount));
    }

    static Instant calculateExpiry(
            Instant now, Instant eventStart, long holdSeconds) {

        if (!eventStart.isAfter(now)) {
            throw new IllegalArgumentException("Event has already started");
        }

        if (holdSeconds <= 0) {
            throw new IllegalArgumentException("Invalid hold duration");
        }

        Instant holdEnd = now.plusSeconds(holdSeconds);

        return holdEnd.isBefore(eventStart) ? holdEnd : eventStart;
    }

    static boolean isExpired(Instant now, Instant expiry) {
        return !now.isBefore(expiry);
    }

    public static void main(String[] args) {
        BigDecimal price = new BigDecimal("250.00");

        System.out.println(calculateTotal(price, 3));

        Clock clock = Clock.fixed(
            Instant.parse("2030-01-01T10:00:00Z"),
            ZoneOffset.UTC
        );

        Instant now = clock.instant();
        Instant eventStart = now.plusSeconds(60);

        Instant expiry = calculateExpiry(now, eventStart, 300);

        System.out.println("Current time: " + now);
        System.out.println("Event start: " + eventStart);
        System.out.println("Expiry: " + expiry);

        System.out.println(isExpired(now, expiry));
        System.out.println(isExpired(expiry, expiry));
    }
}