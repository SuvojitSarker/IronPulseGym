# IronPulse Gym Manager (Updated Role-Based Edition)

A console-based Gym Membership & Workout Attendance Logger built in Core Java with separate **Gym Owner** and **Member Self-Service** portals, automatic unique member ID generation, and multi-month bundle discounts.

## Key Features Included
- **Role-Based Portals:**
  - **Gym Owner Portal (PIN: `admin123`):** Register New Member, View All Members, Search Member by ID, Export Today's Attendance Report & Save.
  - **Member Self-Service Portal:** Register New Membership (with Bundle Offers) and Log Daily Check-In (Attendance).
- **Automatic Unique Member IDs:** Automatically assigns sequential unique IDs (`GYM-101`, `GYM-102`, ...) on every registration.
- **Bundle Offer Discounts:** 3 Months (10% off), 6 Months (15% off), and 12 Months (20% off) across both Basic ($30/mo) and Premium ($50/mo) plans.

## How to Import & Run

### Option 1: IntelliJ IDEA (Recommended)
1. Extract `IronPulseGym-v2.zip`.
2. Open IntelliJ IDEA and click **File > Open**.
3. Select the extracted `IronPulseGym` folder and click **OK**.
4. Open `src/Main.java` and click the green **Run** button (`Main.main()`).

### Option 2: Command Line / Terminal
```bash
cd IronPulseGym
javac -d out src/*.java
java -cp out Main
```
