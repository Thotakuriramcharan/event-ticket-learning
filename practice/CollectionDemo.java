import java.util.*;

public class CollectionDemo {
    public static void main(String[] args) {
        List<String> selected = new ArrayList<>();

        selected.add("B2");
        selected.add("A1");
        selected.add("A1");

        Set<String> distinct = new HashSet<>(selected);
        System.out.println(distinct.size());

        Set<String> sorted = new TreeSet<>(selected);
        System.out.println(sorted);

        Map<String, Boolean> occupied = new HashMap<>();
        occupied.put("A1", true);

        System.out.println(occupied.getOrDefault("A2", false));

        Queue<Integer> q = new ArrayDeque<>();
        q.offer(5);
        q.offer(3);

        System.out.println(q.poll());

        PriorityQueue<Integer> heap = new PriorityQueue<>();
        heap.offer(5);
        heap.offer(3);

        System.out.println(heap.poll());
    }
}