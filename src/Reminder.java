import java.util.*;

public class Reminder {
    private static List<String> reminders = new ArrayList<>();

    public static void addReminder(String note) {
        reminders.add(note);
        System.out.println("✅ Reminder added: " + note);
    }

    public static void showReminders() {
        if (reminders.isEmpty()) {
            System.out.println("📌 No reminders yet!");
        } else {
            System.out.println("📌 Your reminders:");
            for (String r : reminders) {
                System.out.println("- " + r);
            }
        }
    }
}
