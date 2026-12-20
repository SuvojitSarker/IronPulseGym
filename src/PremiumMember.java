import java.time.LocalDate;

// INHERITANCE: PremiumMember also inherits from Member
public class PremiumMember extends Member {
    private static final double MONTHLY_RATE = 50.0;

    public PremiumMember(String memberId, String name, String phone, int months) {
        super(memberId, name, phone, months);
    }

    public PremiumMember(String memberId, String name, String phone, LocalDate joinDate, LocalDate expiryDate) {
        super(memberId, name, phone, joinDate, expiryDate);
    }

    // POLYMORPHISM: Premium plan ($50/month) with 3/6/12-month bundle discounts
    @Override
    public double calculateFee(int months) {
        double subtotal = MONTHLY_RATE * months;
        if (months >= 12) {
            return subtotal * 0.80; // 20% bundle discount
        } else if (months >= 6) {
            return subtotal * 0.85; // 15% bundle discount
        } else if (months >= 3) {
            return subtotal * 0.90; // 10% bundle discount
        }
        return subtotal;
    }

    @Override
    public String getTierName() {
        return "PREMIUM";
    }
}
