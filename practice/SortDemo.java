import java.util.*;

record Candidate(String label, int price) {}

public class SortDemo {
    public static void main(String[] args) {
        List<Candidate> seats = new ArrayList<>(List.of(
            new Candidate("B1", 250),
            new Candidate("A1", 150)
        ));

        seats.sort(Comparator.comparingInt(Candidate::price));

        System.out.println(seats.get(0).label());
    }
}