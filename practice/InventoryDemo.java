public class InventoryDemo {
    static int available(int total, int booked) {
        if (total < 0 || booked < 0 || booked > total) {
            throw new IllegalArgumentException("Invalid counts");
        }

        return total - booked;
    }

    static int countOccupied(boolean[] occupied) {
        int count = 0;

        for (boolean seat : occupied) {
            if (seat) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        String[] labels = {"A1", "A2", "A3"};
        boolean[] occupied = {true, false, false};

        if (labels.length != occupied.length) {
            throw new IllegalArgumentException("Array lengths must match");
        }

        int booked = countOccupied(occupied);

        for (int i = 0; i < labels.length; i++) {
            if (!occupied[i]) {
                System.out.println(labels[i]);
            }
        }

        System.out.println("Total: " + labels.length);
        System.out.println("Booked: " + booked);
        System.out.println("Available: " + available(labels.length, booked));
    }
}