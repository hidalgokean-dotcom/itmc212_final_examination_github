public class InternationalExchangeStudent extends UniversityMember implements Registrable, CourseManageable, Billable, RecordViewable, Clearable, PercentageDiscount {
    private String homeUniversity;
    private String visaStatus;

    public InternationalExchangeStudent(String id, String fullName, String homeUniversity, String visaStatus) {
        super(id, fullName);
        this.homeUniversity = homeUniversity;
        this.visaStatus = (visaStatus == null) ? "EXPIRED" : visaStatus;
    }

    public String getHomeUniversity() {
        return homeUniversity;
    }

    public String getVisaStatus() {
        return visaStatus;
    }

    public void setVisaStatus(String visaStatus) {
        if (visaStatus == null) {
            System.out.println("[ERROR] Visa status cannot be null.");
            return;
        }
        this.visaStatus = visaStatus;
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] Exchange Student " + getFullName() + " from " + homeUniversity + " (Visa: " + visaStatus + ")");
    }

    @Override
    public void enrollCourse(String courseCode, int units) {
        if (units <= 0) {
            System.out.println("[ERROR] Units must be greater than zero.");
            return;
        }
        if (!visaStatus.equalsIgnoreCase("ACTIVE")) {
            System.out.println("[ERROR] Cannot enroll. Visa is not ACTIVE.");
            return;
        }
        addCourse(courseCode, units);
        System.out.println("[ENROLL] Exchange student enrolled in " + courseCode);
    }

    @Override
    public void dropCourse(String courseCode) {
        if (removeCourse(courseCode)) {
            System.out.println("[DROP] Removed " + courseCode + " from exchange record.");
        } else {
            System.out.println("[WARN] Course not found.");
        }
    }

    @Override
    public double calculateAmountDue() {
        double adminFee = 5000.0;
        double foreignStudentSurcharge = 7500.0;
        setBalance(adminFee + foreignStudentSurcharge);
        return getBalance();
    }

    @Override
    public void processPayment(double amount) {
        if (!isValidPayment(amount)) {
            return;
        }
        deductPayment(amount);
        System.out.println("[BILLING] Foreign wire/cash payment of PHP " + amount + ". Remaining: PHP " + getBalance());
    }

    @Override
    public void applyPercentageDiscount(double percentage) {
        if (percentage < 0.0 || percentage > 1.0) {
            System.out.println("[ERROR] Discount rate must be between 0.0 and 1.0.");
            return;
        }
        setBalance(getBalance() - (7500.0 * percentage));
        System.out.println("[GRANT] Applied partner MOU discount to surcharge.");
    }

    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== EXCHANGE RECORD: " + getFullName() + " (" + homeUniversity + ") ===");
        System.out.println("Visa: " + visaStatus + " | Courses: " + getCourses() + " | Due: PHP " + getBalance());
    }

    @Override
    public void approveClearance() {
        if (hasNoBalance() && visaStatus.equalsIgnoreCase("ACTIVE")) {
            setCleared(true);
            System.out.println("[CLEARANCE] Exchange student cleared for departure/exams.");
        } else {
            setCleared(false);
            System.out.println("[CLEARANCE] HOLD: Check balance or visa status.");
        }
    }

    @Override
    public String getSummary() {
        return "[EXCHANGE] " + getId() + " - " + getFullName() + " (" + homeUniversity + ")";
    }
}