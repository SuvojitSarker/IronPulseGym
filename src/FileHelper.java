import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class FileHelper {
    private static final String MEMBER_FILE = "members.csv";

    // FILE HANDLING (WRITE): Saves all members to members.csv
    public static void saveMembers(ArrayList<Member> members) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(MEMBER_FILE))) {
            for (Member m : members) {
                writer.write(m.toCsvString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving members: " + e.getMessage());
        }
    }

    // FILE HANDLING (READ): Loads saved members when program starts
    public static ArrayList<Member> loadMembers() {
        ArrayList<Member> loadedList = new ArrayList<>();
        File file = new File(MEMBER_FILE);

        if (!file.exists()) {
            return loadedList; // Return empty list if first time running
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 6) {
                    String tier = parts[0];
                    String id = parts[1];
                    String name = parts[2];
                    String phone = parts[3];
                    LocalDate joinDate = LocalDate.parse(parts[4]);
                    LocalDate expiryDate = LocalDate.parse(parts[5]);

                    if (tier.equals("PREMIUM")) {
                        loadedList.add(new PremiumMember(id, name, phone, joinDate, expiryDate));
                    } else {
                        loadedList.add(new BasicMember(id, name, phone, joinDate, expiryDate));
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading members: " + e.getMessage());
        }
        return loadedList;
    }

    // FOLDER CREATION + DATE: Creates "Reports_YYYY-MM-DD" folder and writes daily attendance file
    public static void exportDailyReport(ArrayList<AttendanceRecord> logs) {
        String today = LocalDate.now().toString(); // e.g., 2026-12-16
        String folderName = "Reports_" + today;

        // Create the dated folder if it doesn't exist
        File folder = new File(folderName);
        if (!folder.exists()) {
            folder.mkdirs();
        }

        String reportPath = folderName + "/Attendance_" + today + ".txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(reportPath))) {
            writer.write("=== IRONPULSE GYM DAILY ATTENDANCE REPORT (" + today + ") ===");
            writer.newLine();
            writer.write("Total Check-Ins Today: " + logs.size());
            writer.newLine();
            writer.write("------------------------------------------------------------------");
            writer.newLine();

            if (logs.isEmpty()) {
                writer.write("No members checked in during this session.");
            } else {
                for (AttendanceRecord record : logs) {
                    writer.write(record.toString());
                    writer.newLine();
                }
            }
            System.out.println("Report exported successfully to: " + reportPath);
        } catch (IOException e) {
            System.out.println("Error writing attendance report: " + e.getMessage());
        }
    }
}
