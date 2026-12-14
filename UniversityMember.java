import java.util.ArrayList;

public abstract class UniversityMember {
    private String id;
    private String fullName;
    private ArrayList<String> courses = new ArrayList<>();
    private int totalUnits = 0;
    private double balance = 0.0;
    private boolean cleared = false;

    public UniversityMember(String id, String fullName) {
        this.id = id;
        this.fullName = fullName;
    }

    public String getId() { 
        return id; 
    }
    
    public String getFullName() { 
        return fullName; 
    }
    
    public int getTotalUnits() { 
        return totalUnits; 
    }
    
    public double getBalance() { 
        return balance; 
    }
    
    public boolean isCleared() { 
        return cleared; 
    }

    public ArrayList<String> getCourses() {
        return courses;
    }

    protected void setBalance(double balance) {
        this.balance = balance;
    }

    protected void setCleared(boolean cleared) {
        this.cleared = cleared;
    }

    protected void deductUnits(int units) {
        if (units > 0 && this.totalUnits >= units) {
            this.totalUnits -= units;
        }
    }

    protected boolean isValidPayment(double amount) {
        if (amount <= 0) {
            System.out.println("[ERROR] Invalid payment amount.");
            return false;
        }
        return true;
    }

    protected boolean hasNoBalance() {
        return this.balance <= 0;
    }

    protected void addCourse(String courseCode, int unitsToAdd) {
        courses.add(courseCode + " (" + unitsToAdd + ")");
        this.totalUnits += unitsToAdd;
    }

    protected boolean removeCourse(String courseCode) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).startsWith(courseCode)) {
                courses.remove(i);
                return true;
            }
        }
        return false;
    }

    protected void deductPayment(double amount) {
        this.balance -= amount;
    }
}