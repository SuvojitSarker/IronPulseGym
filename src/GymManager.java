import java.util.ArrayList;

public class GymManager {
    // DYNAMIC STORAGE: ArrayLists to hold members and daily check-in logs
    private ArrayList<Member> members;
    private ArrayList<AttendanceRecord> dailyLogs;

    public GymManager() {
        // Load previously saved members when GymManager starts
        this.members = FileHelper.loadMembers();
        this.dailyLogs = new ArrayList<>();
    }

    // Automatically generates a unique ID (e.g., GYM-101, GYM-102...) on every registration
    public String generateUniqueMemberId() {
        int maxNumber = 100;
        for (Member m : members) {
            String id = m.getMemberId().toUpperCase();
            if (id.startsWith("GYM-")) {
                try {
                    int num = Integer.parseInt(id.substring(4));
                    if (num > maxNumber) {
                        maxNumber = num;
                    }
                } catch (NumberFormatException ignored) {
                }
            }
        }

        int nextNumber = maxNumber + 1;
        String candidateId = "GYM-" + nextNumber;
        while (idExists(candidateId)) {
            nextNumber++;
            candidateId = "GYM-" + nextNumber;
        }
        return candidateId;
    }

    private boolean idExists(String id) {
        for (Member m : members) {
            if (m.getMemberId().equalsIgnoreCase(id)) {
                return true;
            }
        }
        return false;
    }

    // Add a new member, save to members.csv, and display their unique ID & discounted fee
    public void registerMember(Member newMember, int months) {
        if (idExists(newMember.getMemberId())) {
            throw new IllegalArgumentException("Member ID '" + newMember.getMemberId() + "' already exists!");
        }
        members.add(newMember);
        FileHelper.saveMembers(members); // Auto-save to file

        String discountLabel = getDiscountLabel(months);
        System.out.println("\nRegistration Successful!");
        System.out.println("Assigned Unique Member ID : " + newMember.getMemberId() + " (Save this ID for daily check-in!)");
        System.out.println("Plan & Duration           : " + newMember.getTierName() + " | " + months + " Month(s)" + discountLabel);
        System.out.printf("Total Fee Paid            : $%.2f%n", newMember.calculateFee(months));
        System.out.println("Valid Until               : " + newMember.getExpiryDate());
    }

    private String getDiscountLabel(int months) {
        if (months >= 12) return " (20% Bundle Discount Applied)";
        if (months >= 6) return " (15% Bundle Discount Applied)";
        if (months >= 3) return " (10% Bundle Discount Applied)";
        return " (Standard Rate)";
    }

    // Find a member by ID or throw our custom exception
    public Member findMemberById(String id) throws MemberNotFoundException {
        for (Member m : members) {
            if (m.getMemberId().equalsIgnoreCase(id.trim())) {
                return m;
            }
        }
        throw new MemberNotFoundException("No member found with ID: " + id);
    }

    // Check in a member for today's workout
    public void checkInMember(String id, String workoutType)
            throws MemberNotFoundException, MembershipExpiredException {
        Member m = findMemberById(id);

        if (!m.isActive()) {
            throw new MembershipExpiredException("Access Denied! " + m.getName()
                    + "'s membership expired on " + m.getExpiryDate() + ". Please contact the owner to renew.");
        }

        AttendanceRecord record = new AttendanceRecord(m.getMemberId(), m.getName(), workoutType);
        dailyLogs.add(record);
        System.out.println("Check-In Successful! Welcome, " + m.getName() + " (" + m.getTierName() + ").");
    }

    public ArrayList<Member> getAllMembers() {
        return members;
    }

    public void exportAndSaveAll() {
        FileHelper.saveMembers(members);
        FileHelper.exportDailyReport(dailyLogs);
    }
}
