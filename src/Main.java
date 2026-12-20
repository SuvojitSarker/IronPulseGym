import java.util.Scanner;

public class Main {
    private static final String OWNER_PIN = "admin123";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GymManager manager = new GymManager();
        boolean appRunning = true;

        System.out.println("Welcome to IronPulse Gym Manager! Loaded " + manager.getAllMembers().size() + " saved members.");

        while (appRunning) {
            System.out.println("\n=== WELCOME TO IRONPULSE GYM ===");
            System.out.println("1. Gym Owner Portal");
            System.out.println("2. Member Self-Service Portal");
            System.out.println("3. Exit & Save");
            System.out.print("Select your role (1-3): ");

            // EXCEPTION HANDLING: Catch invalid inputs and custom errors safely
            try {
                int roleChoice = Integer.parseInt(scanner.nextLine());

                switch (roleChoice) {
                    case 1:
                        System.out.print("Enter Owner PIN: ");
                        String pin = scanner.nextLine().trim();
                        if (OWNER_PIN.equals(pin)) {
                            runOwnerPortal(scanner, manager);
                        } else {
                            System.out.println("Access Denied: Incorrect Owner PIN.");
                        }
                        break;

                    case 2:
                        runMemberPortal(scanner, manager);
                        break;

                    case 3:
                        manager.exportAndSaveAll();
                        System.out.println("All data saved. Goodbye!");
                        appRunning = false;
                        break;

                    default:
                        System.out.println("Invalid selection. Please enter 1, 2, or 3.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Input Error: Please enter a valid number.");
            }
        }
        scanner.close();
    }

    // OWNER PORTAL: Register, View All, Search by ID, Export & Save
    private static void runOwnerPortal(Scanner scanner, GymManager manager) {
        boolean inOwnerMenu = true;

        while (inOwnerMenu) {
            System.out.println("\n--- IRONPULSE GYM OWNER PORTAL ---");
            System.out.println("1. Register New Member");
            System.out.println("2. View All Members");
            System.out.println("3. Search Member by ID");
            System.out.println("4. Export Today's Attendance Report & Save");
            System.out.println("5. Back to Main Role Menu");
            System.out.print("Choose an option (1-5): ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        handleRegistration(scanner, manager);
                        break;

                    case 2:
                        System.out.println("\n--- REGISTERED MEMBERS ---");
                        if (manager.getAllMembers().isEmpty()) {
                            System.out.println("No members registered yet.");
                        } else {
                            for (Member m : manager.getAllMembers()) {
                                System.out.println(m);
                            }
                        }
                        break;

                    case 3:
                        System.out.print("Enter Member ID to Search (e.g., GYM-101): ");
                        String searchId = scanner.nextLine();
                        Member found = manager.findMemberById(searchId);
                        System.out.println("Found: " + found);
                        break;

                    case 4:
                        manager.exportAndSaveAll();
                        break;

                    case 5:
                        inOwnerMenu = false;
                        break;

                    default:
                        System.out.println("Invalid option. Please enter a number between 1 and 5.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Input Error: Please enter a valid number.");
            } catch (MemberNotFoundException | IllegalArgumentException e) {
                System.out.println("Notice: " + e.getMessage());
            }
        }
    }

    // MEMBER PORTAL: Self-Register (with Bundle Offers) & Daily Check-In
    private static void runMemberPortal(Scanner scanner, GymManager manager) {
        boolean inMemberMenu = true;

        while (inMemberMenu) {
            System.out.println("\n--- IRONPULSE MEMBER SELF-SERVICE PORTAL ---");
            System.out.println("1. Register New Membership (Bundle Offers Available)");
            System.out.println("2. Log Daily Check-In (Attendance)");
            System.out.println("3. Back to Main Role Menu");
            System.out.print("Choose an option (1-3): ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        handleRegistration(scanner, manager);
                        break;

                    case 2:
                        System.out.print("Enter Your Unique Member ID: ");
                        String checkId = scanner.nextLine();
                        System.out.print("Workout Focus (e.g., Cardio, Chest, Legs): ");
                        String workout = scanner.nextLine();
                        manager.checkInMember(checkId, workout);
                        break;

                    case 3:
                        inMemberMenu = false;
                        break;

                    default:
                        System.out.println("Invalid option. Please enter 1, 2, or 3.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Input Error: Please enter a valid number.");
            } catch (MemberNotFoundException | MembershipExpiredException | IllegalArgumentException e) {
                System.out.println("Notice: " + e.getMessage());
            }
        }
    }

    // Shared registration workflow with automatic unique ID and bundle offers
    private static void handleRegistration(Scanner scanner, GymManager manager) {
        String autoId = manager.generateUniqueMemberId();
        System.out.println("\n--- NEW MEMBER REGISTRATION ---");
        System.out.println("System Generated Unique ID: " + autoId);

        System.out.print("Enter Full Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Phone Number: ");
        String phone = scanner.nextLine();
        System.out.print("Select Plan (1 = Basic $30/mo, 2 = Premium $50/mo): ");
        int tier = Integer.parseInt(scanner.nextLine());

        System.out.println("Select Membership Package:");
        System.out.println("  1. 1 Month   (Standard Rate)");
        System.out.println("  2. 3 Months  (10% Bundle Discount)");
        System.out.println("  3. 6 Months  (15% Bundle Discount)");
        System.out.println("  4. 12 Months (20% Bundle Discount)");
        System.out.print("Choose package (1-4): ");
        int pkgChoice = Integer.parseInt(scanner.nextLine());

        int months;
        switch (pkgChoice) {
            case 1: months = 1; break;
            case 2: months = 3; break;
            case 3: months = 6; break;
            case 4: months = 12; break;
            default:
                throw new IllegalArgumentException("Invalid package choice. Please select 1 to 4.");
        }

        Member newMember;
        if (tier == 2) {
            newMember = new PremiumMember(autoId, name, phone, months);
        } else if (tier == 1) {
            newMember = new BasicMember(autoId, name, phone, months);
        } else {
            throw new IllegalArgumentException("Invalid plan type. Please enter 1 for Basic or 2 for Premium.");
        }

        manager.registerMember(newMember, months);
    }
}
