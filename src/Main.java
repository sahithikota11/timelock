import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final CapsuleManager manager = new CapsuleManager();

    public static void main(String[] args) {
        System.out.println("================================");
        System.out.println("          TIMELOCK");
        System.out.println("================================");

        boolean running = true;

        while (running) {
            System.out.println("\n1. Create a new capsule");
System.out.println("2. View all capsules");
System.out.println("3. Open a capsule");
System.out.println("4. Search for a capsule");
System.out.println("5. Exit");
            System.out.print("\nChoose an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    createCapsule();
                    break;
                case "2":
                    viewCapsules();
                    break;
                case "3":
                    openCapsule();
                    break;
                case "4":
    searchCapsules();
    break;
case "5":
    running = false;
    System.out.println("Thank you for using TIMELOCK!");
    break;
                default:
                    System.out.println("Invalid option. Please choose 1-4.");
            }
        }

        scanner.close();

    }

    private static void createCapsule() {
        System.out.println("\n--- Create a New Capsule ---");

        System.out.print("Enter a title: ");
        String title = scanner.nextLine().trim();

        System.out.print("Write your message: ");
        String message = scanner.nextLine().trim();

        System.out.print("Enter unlock date (YYYY-MM-DD): ");
        String dateInput = scanner.nextLine().trim();

        try {
            LocalDate unlockDate = LocalDate.parse(dateInput);

            if (unlockDate.isBefore(LocalDate.now())) {
                System.out.println("Unlock date cannot be in the past.");
                return;
            }

            Capsule capsule = new Capsule(title, message, unlockDate);
            manager.addCapsule(capsule);

            System.out.println("Your capsule has been saved!");
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date. Please use YYYY-MM-DD.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void viewCapsules() {
        System.out.println("\n--- Your Capsules ---");

        List<Capsule> capsules = manager.getCapsules();

        if (capsules.isEmpty()) {
            System.out.println("You haven't created any capsules yet.");
            return;
        }

        for (int i = 0; i < capsules.size(); i++) {
            Capsule capsule = capsules.get(i);

            String status = capsule.isUnlocked() ? "UNLOCKED" : "LOCKED";

            System.out.println("\n" + (i + 1) + ". " + capsule.getTitle());
            System.out.println("   Unlock date: " + capsule.getUnlockDate());
            System.out.println("   Status: " + status);
        }
    }

    private static void openCapsule() {
        System.out.print("\nEnter the title of the capsule you want to open: ");
        String title = scanner.nextLine().trim();

        Capsule capsule = manager.findCapsule(title);

        if (capsule == null) {
            System.out.println("Capsule not found.");
            return;
        }

        if (!capsule.isUnlocked()) {
            System.out.println("This capsule is still locked!");
            System.out.println("You can open it on " + capsule.getUnlockDate());
            return;
        }

        System.out.println("\n================================");
        System.out.println("        " + capsule.getTitle());
        System.out.println("================================");
        System.out.println(capsule.getMessage());
        System.out.println("================================");
    }
private static void searchCapsules() {
    System.out.print("\nEnter a title or keyword to search: ");
    String keyword = scanner.nextLine().trim().toLowerCase();

    if (keyword.isEmpty()) {
        System.out.println("Please enter something to search for.");
        return;
    }

    List<Capsule> capsules = manager.getCapsules();
    boolean found = false;

    System.out.println("\n--- Search Results ---");

    for (Capsule capsule : capsules) {
        if (capsule.getTitle().toLowerCase().contains(keyword)) {
            String status = capsule.isUnlocked() ? "UNLOCKED" : "LOCKED";

            System.out.println("\nTitle: " + capsule.getTitle());
            System.out.println("Unlock date: " + capsule.getUnlockDate());
            System.out.println("Status: " + status);

            found = true;
        }
    }

    if (!found) {
        System.out.println("No matching capsules found.");
    }
}
}
