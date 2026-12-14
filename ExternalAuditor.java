import java.util.ArrayList;

public class ExternalAuditor extends UniversityMember implements Registrable, CourseManageable, Billable, RecordViewable, Clearable, PercentageDiscount {
    private String organization;
    private ArrayList<String> auditedCourses = new ArrayList<>();

    public ExternalAuditor(String id, String fullName, String organization) {
        super(id, fullName);
        this.organization = organization;
    }

    public String getOrganization() {
        return organization;
    }

    public ArrayList<String> getAuditedCourses() {
        return auditedCourses;
    } 

    @Override
    public void registerToSystem() {
        System.out.println("[REG] External Auditor " + getFullName() + " from " + organization);
    }

    @Override
    public void enrollCourse(String courseCode, int units) {
        if (courseCode == null) {
            System.out.println("[ERROR] Course code cannot be null.");
            return;
        }
        auditedCourses.add(courseCode + " [AUDIT]");
        System.out.println("[AUDIT] Added " + courseCode + " to audit list.");
    }

    @Override
    public void dropCourse(String courseCode) {
        for (int i = 0; i < auditedCourses.size(); i++) {
            if (auditedCourses.get(i).startsWith(courseCode)) {
                auditedCourses.remove(i);
                System.out.println("[AUDIT] Removed " + courseCode);
                return;
            }
        }
        System.out.println("[WARN] Course not found.");
    }

    @Override
    public double calculateAmountDue() {
        setBalance(auditedCourses.size() * 2000.0);
        return getBalance();
    }

    @Override
    public void processPayment(double amount) {
        if (!isValidPayment(amount)) {
            return;
        }
        deductPayment(amount);
        System.out.println("[BILLING] Audit fee paid: PHP " + amount + ". Remaining: PHP " + getBalance());
    }

    @Override
    public void applyPercentageDiscount(double percentage) {
        if (percentage < 0.0 || percentage > 1.0) {
            System.out.println("[ERROR] Discount rate must be between 0.0 and 1.0.");
            return;
        }
        setBalance(getBalance() - (getBalance() * percentage));
        System.out.println("[BILLING] Corporate partner discount applied.");
    }

    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== CERTIFICATE OF ATTENDANCE (NO CREDIT): " + getFullName() + " ===");
        System.out.println("Audited Courses: " + auditedCourses);
    }

    @Override
    public void approveClearance() {
        boolean clearedStatus = hasNoBalance();
        setCleared(clearedStatus);
        System.out.println("[CLEARANCE] Library/Campus pass " + (clearedStatus ? "ACTIVE" : "SUSPENDED"));
    }

    @Override
    public String getSummary() {
        return "[AUDITOR] " + getId() + " - " + getFullName() + " (" + organization + ")";
    }
}