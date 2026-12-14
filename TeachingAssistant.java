public class TeachingAssistant extends UniversityMember implements Registrable, CourseManageable, Billable, RecordViewable, Clearable, StipendAdjustable {
    private String assignedCourse;
    private double monthlyStipend = 18000.0;

    public TeachingAssistant(String id, String fullName, String assignedCourse) {
        super(id, fullName);
        this.assignedCourse = assignedCourse;
    }

    public String getAssignedCourse() {
        return assignedCourse;
    }

    @Override
    public double getMonthlyStipend() {
        return monthlyStipend;
    }

    public void setMonthlyStipend(double monthlyStipend) {
        if (monthlyStipend < 0) {
            System.out.println("[ERROR] Monthly stipend cannot be negative.");
            return;
        }
        this.monthlyStipend = monthlyStipend;
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] Teaching Assistant " + getFullName() + " assigned to assist " + assignedCourse);
    }

    @Override
    public void enrollCourse(String courseCode, int u) {
        if (u <= 0) {
            System.out.println("[ERROR] Units must be greater than zero.");
            return;
        }
        addCourse(courseCode, u);
        System.out.println("[ENROLL] TA " + getFullName() + " enrolled in " + courseCode);
    }

    @Override
    public void dropCourse(String courseCode) {
        if (removeCourse(courseCode)) {
            System.out.println("[DROP] TA dropped " + courseCode);
        } else {
            System.out.println("[WARN] Course not found.");
        }
    }

    @Override
    public double calculateAmountDue() {
        double grossTuition = (getTotalUnits() * 2800.0) + 6000.0;
        setBalance(grossTuition - monthlyStipend);
        return getBalance();
    }

    @Override
    public void processPayment(double amount) {
        if (!isValidPayment(amount)) {
            return;
        }
        deductPayment(amount);
        System.out.println("[BILLING] TA Ledger adjusted by PHP " + amount + ". Net Balance: PHP " + getBalance());
    }

    @Override
    public void increaseStipend(double percentage) {
        if (percentage <= 0) {
            System.out.println("[ERROR] Stipend increase percentage must be greater than zero.");
            return;
        }
        monthlyStipend += (monthlyStipend * percentage);
        System.out.println("[PAYROLL] Increased TA stipend to PHP " + monthlyStipend);
    }

    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== TA RECORD: " + getFullName() + " (Assisting: " + assignedCourse + ") ===");
        System.out.println("Enrolled: " + getCourses() + " | Net Ledger: PHP " + getBalance());
    }

    @Override
    public void approveClearance() {
        if (hasNoBalance()) {
            setCleared(true);
            System.out.println("[CLEARANCE] TA " + getFullName() + " cleared.");
        } else {
            setCleared(false);
            System.out.println("[CLEARANCE] HOLD: TA owes PHP " + getBalance());
        }
    }

    @Override
    public String getSummary() {
        return "[TA] " + getId() + " - " + getFullName() + " (Assisting: " + assignedCourse + ")";
    }
}