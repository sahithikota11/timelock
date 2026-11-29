import java.time.LocalDate;

public class Capsule {
    private String title;
    private String message;
    private LocalDate unlockDate;

    public Capsule(String title, String message, LocalDate unlockDate) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }

        if (message == null || message.trim().isEmpty()) {
            throw new IllegalArgumentException("Message cannot be empty.");
        }

        if (unlockDate == null) {
            throw new IllegalArgumentException("Unlock date cannot be empty.");
        }

        this.title = title;
        this.message = message;
        this.unlockDate = unlockDate;
    }

    public String getTitle() {
        return title;
    }

    public String getMessage() {
        return message;
    }

    public LocalDate getUnlockDate() {
        return unlockDate;
    }

    public boolean isUnlocked() {
        return !LocalDate.now().isBefore(unlockDate);
    }
}
