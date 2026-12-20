// CUSTOM EXCEPTION: Thrown when a searched Member ID does not exist
public class MemberNotFoundException extends Exception {
    public MemberNotFoundException(String message) {
        super(message);
    }
}
