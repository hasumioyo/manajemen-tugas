import java.time.LocalDateTime;
import java.util.ArrayList;

public class Reminder {
    public static void showNearestReminder(Mahasiswa mahasiswa) {
        ArrayList<Assignment> assignments = mahasiswa.getAssignments();

        if (assignments.isEmpty()) return;

        LocalDateTime now = LocalDateTime.now();
        Assignment nearest = null;

        for (Assignment a : assignments) {
            if (a.getStatus() != Status.DONE && a.getDueDate().isAfter(now)) {
                if (nearest == null || a.getDueDate().isBefore(nearest.getDueDate())) {
                    nearest = a;
                }
            }
        }

        if (nearest != null) {
            System.out.println("Reminder: Nearest Deadline");
            nearest.simpleDisplay();
        }
    }
}
