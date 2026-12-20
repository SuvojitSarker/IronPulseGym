import java.time.LocalDate;

// ABSTRACTION: Cannot create a plain "Member", must be Basic or Premium
public abstract class Member {
    // ENCAPSULATION: Private variables protected by getters and setters
    private String memberId;
    private String name;
    private String phone;
    private LocalDate joinDate;
    private LocalDate expiryDate;

    // CONSTRUCTOR 1: Used when registering a brand-new member today
    public Member(String memberId, String name, String phone, int months) {
        setMemberId(memberId);
        setName(name);
        setPhone(phone);
        this.joinDate = LocalDate.now();
        this.expiryDate = this.joinDate.plusMonths(months);
    }

    // CONSTRUCTOR 2 (Overloaded): Used when loading saved members from a file
    public Member(String memberId, String name, String phone, LocalDate joinDate, LocalDate expiryDate) {
        this.memberId = memberId;
        this.name = name;
        this.phone = phone;
        this.joinDate = joinDate;
        this.expiryDate = expiryDate;
    }

    // ABSTRACT METHODS: Child classes MUST write their own version of these
    public abstract double calculateFee(int months);
    public abstract String getTierName();

    // Helper method to check if membership is still valid today
    public boolean isActive() {
        return !LocalDate.now().isAfter(expiryDate);
    }

    // Renew membership by adding more months
    public void renewPlan(int months) {
        if (months <= 0) {
            throw new IllegalArgumentException("Months must be at least 1.");
        }
        // If already expired, start from today; otherwise extend from current expiry date
        if (isActive()) {
            this.expiryDate = this.expiryDate.plusMonths(months);
        } else {
            this.expiryDate = LocalDate.now().plusMonths(months);
        }
    }

    // GETTERS AND SETTERS (with simple validation)
    public String getMemberId() { return memberId; }
    public void setMemberId(String memberId) {
        if (memberId == null || memberId.trim().isEmpty()) {
            throw new IllegalArgumentException("Member ID cannot be empty.");
        }
        this.memberId = memberId.trim().toUpperCase();
    }

    public String getName() { return name; }
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    public String getPhone() { return phone; }
    public void setPhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            throw new IllegalArgumentException("Phone cannot be empty.");
        }
        this.phone = phone.trim();
    }

    public LocalDate getJoinDate() { return joinDate; }
    public LocalDate getExpiryDate() { return expiryDate; }

    // Formats member data as a comma-separated line for saving to members.csv
    public String toCsvString() {
        return getTierName() + "," + memberId + "," + name + "," + phone + "," + joinDate + "," + expiryDate;
    }

    @Override
    public String toString() {
        String status = isActive() ? "ACTIVE" : "EXPIRED";
        return String.format("[%s] %-7s | %-15s | Phone: %-12s | Expires: %s (%s)",
                memberId, getTierName(), name, phone, expiryDate, status);
    }
}
