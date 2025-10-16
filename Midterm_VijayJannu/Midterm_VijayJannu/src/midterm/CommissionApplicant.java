package midterm;

/** CommissionApplicant: earnings = grossSales * commissionRate with basic validation. */
public class CommissionApplicant extends Applicant {

    private double grossSales;
    private double commissionRate;

    public CommissionApplicant(String firstName, String lastName, String socialInsuranceNumber,
                               double grossSales, double commissionRate) {
        super(firstName, lastName, socialInsuranceNumber);
        setGrossSales(grossSales);
        setCommissionRate(commissionRate);
    }

    public double getGrossSales() { return grossSales; }
    public void setGrossSales(double grossSales) {
        if (grossSales < 0) throw new IllegalArgumentException("Gross sales must be non-negative.");
        this.grossSales = grossSales;
    }

    public double getCommissionRate() { return commissionRate; }
    public void setCommissionRate(double commissionRate) {
        if (commissionRate < 0 || commissionRate > 1)
            throw new IllegalArgumentException("Commission rate must be between 0.0 and 1.0.");
        this.commissionRate = commissionRate;
    }

    @Override
    public double earnings() { return grossSales * commissionRate; }

    @Override
    public String toString() {
        return String.format("CommissionApplicant{%s, grossSales=%.2f, commissionRate=%.2f, earnings=%.2f}",
                super.toString(), grossSales, commissionRate, earnings());
    }
}
