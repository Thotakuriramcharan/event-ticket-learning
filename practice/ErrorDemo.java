public class ErrorDemo {
    static int seats(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("Choose seats");
        }

        return n;
    }

    public static void main(String[] args) {
        try {
            System.out.println(seats(0));
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        } finally {
            System.out.println("Request complete");
        }
    }
}