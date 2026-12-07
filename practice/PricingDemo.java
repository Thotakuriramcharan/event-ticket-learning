interface PricingPolicy {
    int total(int seats);
}

class RegularPricing implements PricingPolicy {
    public int total(int seats) {
        return 250 * seats;
    }
}

class StudentPricing implements PricingPolicy {
    public int total(int seats) {
        return 150 * seats;
    }
}

public class PricingDemo {
    static void printPrice(PricingPolicy p) {
        System.out.println(p.total(2));
    }

    public static void main(String[] args) {
        printPrice(new RegularPricing());
        printPrice(new StudentPricing());
    }
}