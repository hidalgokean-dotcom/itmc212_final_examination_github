
import java.util.ArrayList;
import java.util.Scanner;

public class UniversityLegacySystem {
    private static ArrayList<Registrable> database = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        database.add(new RegularUndergrad("2026-001", "Maria Santos", "BS Information Technology"));
        database.add(new GraduateStudent("2026-002", "Juan Dela Cruz", "AI in Distributed Systems"));
        database.add(new InternationalExchangeStudent("2026-003", "Kenji Takahashi", "Tokyo Tech", "ACTIVE"));
        database.add(new TeachingAssistant("2026-004", "Elena Reyes", "CS101 - Intro to Programming"));
        database.add(new ExternalAuditor("2026-005", "Carlos Mendoza", "Department of Science and Tech"));

        boolean running = true;

        while (running) {
            System.out.println("\n=======================================================");
            System.out.println("   UNIVERSITY ENROLLMENT & BILLING SYSTEM (LEGACY v1)  ");
            System.out.println("=======================================================");
            System.out.println("1. List All Registered Records");
            System.out.println("2. Register New Person");
            System.out.println("3. Enroll Course");
            System.out.println("4. Assess Tuition / Billing & Apply Grant");
            System.out.println("5. Process Payment");
            System.out.println("6. View Official Record & Check Clearance");
            System.out.println("7. Special Administrative Update");
            System.out.println("0. Exit System");
            System.out.print("Select option: ");

            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                for (int i = 0; i < database.size(); i++) {
                    Registrable entity = database.get(i);
                    System.out.println(i + ": " + entity.getSummary());
                }

            } else if (choice.equals("2")) {
                System.out.print("Type (1=Undergrad, 2=Grad, 3=Exchange, 4=TA, 5=Auditor): ");
                String type = scanner.nextLine();

                System.out.print("Enter ID: ");
                String id = scanner.nextLine();

                System.out.print("Enter Full Name: ");
                String name = scanner.nextLine();

                if (type.equals("1")) {
                    System.out.print("Enter Degree Program: ");
                    String prog = scanner.nextLine();

                    RegularUndergrad u = new RegularUndergrad(id, name, prog);
                    u.registerToSystem();
                    database.add(u);

                } else if (type.equals("2")) {
                    System.out.print("Enter Thesis Topic: ");
                    String topic = scanner.nextLine();

                    GraduateStudent g = new GraduateStudent(id, name, topic);
                    g.registerToSystem();
                    database.add(g);

                } else if (type.equals("3")) {
                    System.out.print("Enter Home University: ");
                    String uni = scanner.nextLine();

                    System.out.print("Enter Visa Status (ACTIVE/EXPIRED): ");
                    String visa = scanner.nextLine();

                    InternationalExchangeStudent ex =
                            new InternationalExchangeStudent(id, name, uni, visa);
                    ex.registerToSystem();
                    database.add(ex);

                } else if (type.equals("4")) {
                    System.out.print("Enter Assigned Course to Assist: ");
                    String course = scanner.nextLine();

                    TeachingAssistant ta = new TeachingAssistant(id, name, course);
                    ta.registerToSystem();
                    database.add(ta);

                } else if (type.equals("5")) {
                    System.out.print("Enter External Organization: ");
                    String org = scanner.nextLine();

                    ExternalAuditor au = new ExternalAuditor(id, name, org);
                    au.registerToSystem();
                    database.add(au);

                } else {
                    System.out.println("[ERROR] Unknown type.");
                }

            } else if (choice.equals("3")) {
                Registrable entity = selectEntity();

                if (entity instanceof CourseManageable enrollable) {
                    System.out.print("Course Code (e.g., IT202): ");
                    String code = scanner.nextLine();

                    System.out.print("Units: ");
                    int units = Integer.parseInt(scanner.nextLine());

                    enrollable.enrollCourse(code, units);
                }

            } else if (choice.equals("4")) {
                Registrable entity = selectEntity();

                if (entity instanceof Billable billing) {
                    double initialDue = billing.calculateAmountDue();

                    System.out.println("[ASSESSMENT] Initial Computed Amount: PHP " + initialDue);
                    System.out.print("Apply Grant/Discount or Adjust Stipend? (y/n): ");

                    if (scanner.nextLine().equalsIgnoreCase("y")) {
                        if (entity instanceof ResearchGrant grant) {
                            System.out.print("Enter flat research grant in PHP: ");
                            grant.applyResearchGrant(Double.parseDouble(scanner.nextLine()));

                        } else if (entity instanceof PercentageDiscount discount) {
                            System.out.print("Enter discount rate (e.g., 0.20 for 20%): ");
                            discount.applyPercentageDiscount(Double.parseDouble(scanner.nextLine()));

                        } else if (entity instanceof StipendAdjustable payroll) {
                            System.out.print("Enter stipend increase rate (e.g., 0.10 for 10%): ");
                            payroll.increaseStipend(Double.parseDouble(scanner.nextLine()));

                        } else {
                            System.out.println("[WARN] No grant, discount or stipend adjustment available.");
                        }

                        System.out.println("[ASSESSMENT] Updated Amount: PHP " + billing.calculateAmountDue());
                    }
                }

            } else if (choice.equals("5")) {
                Registrable entity = selectEntity();

                if (entity instanceof Billable billing) {
                    System.out.print("Enter Payment Amount (PHP): ");
                    double amt = Double.parseDouble(scanner.nextLine());
                    billing.processPayment(amt);
                }

            } else if (choice.equals("6")) {
                Registrable entity = selectEntity();

                if (entity instanceof RecordViewable record) {
                    record.issueTranscriptOrRecord();
                }

                if (entity instanceof Clearable clearance) {
                    clearance.approveClearance();
                }

            } else if (choice.equals("7")) {
                Registrable target = selectEntity();

                if (target == null) {
                    continue;
                }

                System.out.println("1. Update Thesis Topic (Grad Only)");
                System.out.println("2. Update Visa Status (Exchange Only)");
                System.out.println("3. Update Stipend Amount (TA Only)");
                System.out.print("Select attribute to update: ");

                String sub = scanner.nextLine();

                if (sub.equals("1")) {
                    if (target instanceof GraduateStudent grad) {
                        System.out.print("New Thesis Topic: ");
                        grad.setThesisTopic(scanner.nextLine());
                        System.out.println("Updated successfully.");
                    } else {
                        System.out.println("[WARN] This record is not a Graduate Student.");
                    }

                } else if (sub.equals("2")) {
                    if (target instanceof InternationalExchangeStudent ex) {
                        System.out.print("New Visa Status: ");
                        ex.setVisaStatus(scanner.nextLine());
                        System.out.println("Updated successfully.");
                    } else {
                        System.out.println("[WARN] This record is not an Exchange Student.");
                    }

                } else if (sub.equals("3")) {
                    if (target instanceof TeachingAssistant ta) {
                        System.out.print("New Monthly Stipend: ");
                        ta.setMonthlyStipend(Double.parseDouble(scanner.nextLine()));
                        System.out.println("Updated successfully.");
                    } else {
                        System.out.println("[WARN] This record is not a Teaching Assistant.");
                    }

                } else {
                    System.out.println("[ERROR] Invalid update option.");
                }

            } else if (choice.equals("0")) {
                running = false;
                System.out.println("Shutting down University Legacy System...");

            } else {
                System.out.println("Invalid option.");
            }
        }

        scanner.close();
    }

    private static Registrable selectEntity() {
        if (database.isEmpty()) {
            System.out.println("[ERROR] No records available.");
            return null;
        }

        System.out.println("\nRegistered Records:");

        for (int i = 0; i < database.size(); i++) {
            System.out.println(i + ": " + database.get(i).getSummary());
        }

        System.out.print("Enter Record Index (0 to " + (database.size() - 1) + "): ");

        try {
            int idx = Integer.parseInt(scanner.nextLine());

            if (idx < 0 || idx >= database.size()) {
                System.out.println("[ERROR] Invalid index.");
                return null;
            }

            return database.get(idx);

        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Please enter a valid numeric index.");
            return null;
        }
    }
}
