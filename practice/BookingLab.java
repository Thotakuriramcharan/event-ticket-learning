import java.util.*;

public class BookingLab {
    private final Set<String> free =
        new HashSet<>(List.of("A1", "A2"));

    private final Map<UUID, List<String>> held =
        new HashMap<>();

    UUID reserve(List<String> requested) {
        Set<String> distinct = new HashSet<>(requested);

        if (requested.isEmpty()
                || distinct.size() != requested.size()
                || !free.containsAll(requested)) {
            throw new IllegalStateException(
                "Unavailable selection");
        }

        UUID id = UUID.randomUUID();

        free.removeAll(requested);
        held.put(id, List.copyOf(requested));

        return id;
    }

    void cancel(UUID id) {
        List<String> labels = held.remove(id);

        if (labels == null) {
            throw new IllegalArgumentException(
                "Unknown ID");
        }

        free.addAll(labels);
    }

    public static void main(String[] args) {
        BookingLab lab = new BookingLab();

        UUID id = lab.reserve(List.of("A1"));

        System.out.println(lab.free);

        lab.cancel(id);

        System.out.println(lab.free.size());
    }
}