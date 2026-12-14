public class RegularUndergrad extends UniversityMember implements Registrable, CourseManageable, Billable, RecordViewable, Clearable, PercentageDiscount {
    private String program;
    private double discountRate = 0.0;

    public RegularUndergrad(String id, String fullName, String program) {
        super(id, fullName);
        this.program = program;
    }

    public String getProgram() {
        return program;
    }

    public double getDiscountRate() {
        return discountRate;
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] Undergrad " + getFullName() + " (" + getId() + ") registered under " + program);
    }

    @Override
    public void enrollCourse(String courseCode, int units) {
        if (units <= 0) {
            System.out.println("[ERROR] Units must be greater than zero.");
            return;
        }
        if (getTotalUnits() + units > 24) {
            System.out.println("[ERROR] Max unit load (24) exceeded for " + getFullName());
            return;
        }
        addCourse(courseCode, units);
        System.out.println("[ENROLL] Added " + courseCode + " to " + getFullName());
    }

    @Override
    public void dropCourse(String courseCode) {
        if (removeCourse(courseCode)) {
            deductUnits(3);
            System.out.println("[DROP] Dropped " + courseCode + " for " + getFullName());
        } else {
            System.out.println("[WARN] Course not found.");
        }
    }

    @Override
    public double calculateAmountDue() {
        double ratePerUnit = 1500.0;
        double miscFee = 4500.0;
        double gross = (getTotalUnits() * ratePerUnit) + miscFee;
        setBalance(gross - (gross * discountRate));
        return getBalance();
    }

    @Override
    public void processPayment(double amount) {
        if (!isValidPayment(amount)) {
            return;
        }
        deductPayment(amount);
        System.out.println("[BILLING] Payment of PHP " + amount
                + " received. Remaining balance: PHP " + getBalance());
    }

    @Override
    public void applyPercentageDiscount(double percentage) {
        if (percentage < 0.0 || percentage > 1.0) {
            System.out.println("[ERROR] Discount rate must be between 0.0 and 1.0.");
            return;
        }
        this.discountRate = percentage;
        System.out.println("[GRANT] Applied " + (percentage * 100) + "% discount to " + getFullName());
    }

    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== OFFICIAL RECORD: " + getFullName() + " [" + getId() + "] ===");
        System.out.println("Program: " + program + " | Units: " + getTotalUnits());
        System.out.println("Courses: " + getCourses());
        System.out.println("Current Balance: PHP " + getBalance());
    }

    @Override
    public void approveClearance() {
        if (hasNoBalance()) {
            setCleared(true);
            System.out.println("[CLEARANCE] " + getFullName() + " is CLEARED for exams.");
        } else {
            setCleared(false);
            System.out.println("[CLEARANCE] HOLD: " + getFullName() + " still owes PHP " + getBalance());
        }
    }

    @Override
    public String getSummary() {
        return "[UNDERGRAD] " + getId() + " - " + getFullName() + " (" + program + ")";
    }
}