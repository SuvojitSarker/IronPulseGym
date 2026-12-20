import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class AttendanceRecord {
    private String memberId;
    private String memberName;
    private String workoutType;
    private LocalDate date;
    private String checkInTime;

    // Constructor
    public AttendanceRecord(String memberId, String memberName, String workoutType) {
        this.memberId = memberId;
        this.memberName = memberName;
        this.workoutType = workoutType;
        this.date = LocalDate.now();
        this.checkInTime = LocalTime.now().format(DateTimeFormatter.ofPattern("hh:mm a"));
    }

    // Getters
    public String getMemberId() { return memberId; }
    public String getMemberName() { return memberName; }
    public String getWorkoutType() { return workoutType; }
    public LocalDate getDate() { return date; }
    public String getCheckInTime() { return checkInTime; }

    @Override
    public String toString() {
        return String.format("Date: %s | Time: %s | ID: %-7s | Name: %-15s | Workout: %s",
                date, checkInTime, memberId, memberName, workoutType);
    }
}
