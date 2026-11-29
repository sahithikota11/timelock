import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CapsuleManager {
    private final List<Capsule> capsules;
    private final Path storageDirectory;

    public CapsuleManager() {
        capsules = new ArrayList<>();
        storageDirectory = Path.of("capsules");
        loadCapsules();
    }

    public void addCapsule(Capsule capsule) {
        capsules.add(capsule);
        saveCapsule(capsule);
    }

    private void saveCapsule(Capsule capsule) {
        try {
            Files.createDirectories(storageDirectory);

            String fileName = "capsule-" + System.currentTimeMillis() + ".txt";
            Path file = storageDirectory.resolve(fileName);

            List<String> lines = List.of(
                capsule.getTitle(),
                capsule.getUnlockDate().toString(),
                capsule.getMessage()
            );

            Files.write(file, lines, StandardCharsets.UTF_8);
        } catch (IOException e) {
            System.out.println("Could not save capsule: " + e.getMessage());
        }
    }

    private void loadCapsules() {
        try {
            if (!Files.exists(storageDirectory)) {
                return;
            }

            try (var files = Files.list(storageDirectory)) {
                files.filter(path -> path.toString().endsWith(".txt"))
                     .forEach(this::readCapsule);
            }
        } catch (IOException e) {
            System.out.println("Could not load capsules: " + e.getMessage());
        }
    }

    private void readCapsule(Path file) {
        try {
            List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);

            if (lines.size() < 3) {
                return;
            }

            String title = lines.get(0);
            LocalDate unlockDate = LocalDate.parse(lines.get(1));
            String message = String.join("\n", lines.subList(2, lines.size()));

            capsules.add(new Capsule(title, message, unlockDate));
        } catch (IOException | RuntimeException e) {
            System.out.println("Skipping invalid capsule file: " + file.getFileName());
        }
    }

    public List<Capsule> getCapsules() {
        return new ArrayList<>(capsules);
    }

    public Capsule findCapsule(String title) {
        for (Capsule capsule : capsules) {
            if (capsule.getTitle().equalsIgnoreCase(title)) {
                return capsule;
            }
        }

        return null;
    }
}
