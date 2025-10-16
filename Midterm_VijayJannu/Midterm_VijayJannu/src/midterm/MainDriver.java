package midterm;

/**
 * Driver class:
 * Creates 3 HourlyApplicant and 3 CommissionApplicant instances
 * and prints their details and earnings.
 */
public class MainDriver {
    public static void main(String[] args) {
        System.out.println("=== Hourly Applicants ===");
        HourlyApplicant h1 = new HourlyApplicant("Ajay", "Jannu", "123-456-789", 22.50, 40);
        HourlyApplicant h2 = new HourlyApplicant("Vijay", "Jannu", "234-567-890", 18.75, 32.5);
        HourlyApplicant h3 = new HourlyApplicant("Kiranmai", "Mekala", "345-678-901", 30.00, 10);

        System.out.println(h1);
        System.out.println(h2);
        System.out.println(h3);

        System.out.println("\n=== Commission Applicants ===");
        CommissionApplicant c1 = new CommissionApplicant("Abhi", "Kondeti", "456-789-012", 12000.00, 0.08);
        CommissionApplicant c2 = new CommissionApplicant("Eva", "Adams", "567-890-123", 5000.00, 0.12);
        CommissionApplicant c3 = new CommissionApplicant("Javeed", "Akthar", "678-901-234", 25000.00, 0.05);

        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);

        System.out.println("\nDone.");
    }
}
