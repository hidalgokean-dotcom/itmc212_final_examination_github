public class GraduateStudent extends UniversityMember implements Registrable, CourseManageable, Billable, RecordViewable, Clearable, ResearchGrant {
    private String thesisTopic;
    private double researchGrant = 0.0;

    public GraduateStudent(String id, String fullName, String thesisTopic) {
        super(id, fullName);
        this.thesisTopic = (thesisTopic == null) ? "Undecided" : thesisTopic;
    }

    public String getThesisTopic() {
        return thesisTopic;
    }

    public void setThesisTopic(String thesisTopic) {
        if (thesisTopic == null) {
            System.out.println("[ERROR] Thesis topic cannot be null.");
            return;
        }
        this.thesisTopic = thesisTopic;
    }

    public double getResearchGrant() {
        return researchGrant;
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] Grad Student " + getFullName() + " (" + getId() + ") | Thesis: " + thesisTopic);
    }

    @Override
    public void enrollCourse(String courseCode, int units) {
        if (units <= 0) {
            System.out.println("[ERROR] Units must be greater than zero.");
            return;
        }
        if (getTotalUnits() + units > 12) {
            System.out.println("[ERROR] Grad max unit load (12) exceeded for " + getFullName());
            return;
        }
        addCourse(courseCode, units);
        System.out.println("[ENROLL] Added grad course " + courseCode + " to " + getFullName());
    }

    @Override
    public void dropCourse(String courseCode) {
        if (removeCourse(courseCode)) {
            deductUnits(3);
            System.out.println("[DROP] Dropped grad course " + courseCode);
        } else {
            System.out.println("[WARN] Course not found.");
        }
    }

    @Override
    public double calculateAmountDue() {
        double ratePerUnit = 2800.0;
        double labAndLibraryFee = 6000.0;
        double gross = (getTotalUnits() * ratePerUnit) + labAndLibraryFee;
        double netBalance = gross - researchGrant;
        if (netBalance < 0) {
            netBalance = 0;
        }
        setBalance(netBalance);
        return getBalance();
    }

    @Override
    public void processPayment(double amount) {
        if (!isValidPayment(amount)) {
            return;
        }
        deductPayment(amount);
        System.out.println("[BILLING] Grad payment of PHP " + amount
                + " received. Remaining balance: PHP " + getBalance());
    }

    @Override
    public void applyResearchGrant(double flatAmount) {
        if (flatAmount < 0) {
            System.out.println("[ERROR] Research grant cannot be negative.");
            return;
        }
        this.researchGrant = flatAmount;
        System.out.println("[GRANT] Applied research grant of PHP " + flatAmount + " to " + getFullName());
    }

    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== GRADUATE RECORD: " + getFullName() + " [" + getId() + "] ===");
        System.out.println("Thesis: " + thesisTopic + " | Units: " + getTotalUnits());
        System.out.println("Courses: " + getCourses());
        System.out.println("Current Balance: PHP " + getBalance());
    }

    @Override
    public void approveClearance() {
        if (hasNoBalance()) {
            setCleared(true);
            System.out.println("[CLEARANCE] Grad student " + getFullName() + " is CLEARED.");
        } else {
            setCleared(false);
            System.out.println("[CLEARANCE] HOLD: Balance remaining PHP " + getBalance());
        }
    }

    @Override
    public String getSummary() {
        return "[GRAD] " + getId() + " - " + getFullName() + " (Thesis: " + thesisTopic + ")";
    }
}