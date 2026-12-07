enum DemoStatus {
    AVAILABLE,
    RESERVED,
    BOOKED
}

class DemoSeat {
    private final String label;
    private DemoStatus status = DemoStatus.AVAILABLE;
    private String owner = null;

    DemoSeat(String label) {
        this.label = label;
    }

    String label() {
        return label;
    }

    DemoStatus status() {
        return status;
    }

    String owner() {
        return owner;
    }

    void reserve(String requester) {
        if (requester == null || requester.isBlank()) {
            throw new IllegalArgumentException("Invalid customer ID");
        }

        if (status != DemoStatus.AVAILABLE) {
            throw new IllegalStateException("Seat is not free");
        }

        owner = requester;
        status = DemoStatus.RESERVED;
    }

    void confirm(String requester) {
        if (status != DemoStatus.RESERVED) {
            throw new IllegalStateException("Reserve first");
        }

        if (!owner.equals(requester)) {
            throw new IllegalStateException("Not the reservation owner");
        }

        status = DemoStatus.BOOKED;
    }

    void release(String requester) {
        if (status == DemoStatus.AVAILABLE) {
            throw new IllegalStateException("Already free");
        }

        if (!owner.equals(requester)) {
            throw new IllegalStateException("Not the reservation owner");
        }

        owner = null;
        status = DemoStatus.AVAILABLE;
    }
}

public class SeatDemo {
    public static void main(String[] args) {
    DemoSeat s = new DemoSeat("A1");

    s.reserve("C101");
    System.out.println(s.status());
    System.out.println(s.owner());

    s.confirm("C101");
    System.out.println(s.status());

    s.release("C101");
    System.out.println(s.status());
    System.out.println(s.owner());
}
}