// CUSTOM EXCEPTION: Thrown when an expired member tries to check in
public class MembershipExpiredException extends Exception {
    public MembershipExpiredException(String message) {
        super(message);
    }
}
