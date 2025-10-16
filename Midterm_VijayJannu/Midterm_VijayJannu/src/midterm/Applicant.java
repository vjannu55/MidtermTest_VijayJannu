package midterm;

/**
 * Abstract base class representing an applicant.
 * Common identity fields live here and a polymorphic earnings() method
 * is implemented by subclasses (HourlyApplicant, CommissionApplicant).
 */
public abstract class Applicant {
    private String firstName;
    private String lastName;
    private String socialInsuranceNumber; // Basic validation: non-empty

    protected Applicant(String firstName, String lastName, String socialInsuranceNumber) {
        setFirstName(firstName);
        setLastName(lastName);
        setSocialInsuranceNumber(socialInsuranceNumber);
    }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) {
        if (firstName == null || firstName.trim().isEmpty())
            throw new IllegalArgumentException("First name must not be empty.");
        this.firstName = firstName.trim();
    }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) {
        if (lastName == null || lastName.trim().isEmpty())
            throw new IllegalArgumentException("Last name must not be empty.");
        this.lastName = lastName.trim();
    }

    public String getSocialInsuranceNumber() { return socialInsuranceNumber; }
    public void setSocialInsuranceNumber(String socialInsuranceNumber) {
        if (socialInsuranceNumber == null || socialInsuranceNumber.trim().isEmpty())
            throw new IllegalArgumentException("Social Insurance Number must not be empty.");
        this.socialInsuranceNumber = socialInsuranceNumber.trim();
    }

    /** Calculate earnings for the applicant (implemented by subclasses). */
    public abstract double earnings();

    @Override
    public String toString() {
        return String.format("%s %s (SIN: %s)", firstName, lastName, socialInsuranceNumber);
    }
}
