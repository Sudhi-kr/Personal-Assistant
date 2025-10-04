import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.println("👋 Hello! I am your Personal Assistant.");

        while (true) {
            System.out.print("\nEnter a command (or type 'exit'): ");
            String command = sc.nextLine().toLowerCase();

            if (command.equals("exit")) {
                System.out.println("Goodbye 👋");
                Voice.speak("Goodbye!");
                break;
            } 
            else if (command.contains("time")) {
                String time = java.time.LocalTime.now().toString();
                System.out.println("🕒 Current Time: " + time);
                Voice.speak("The current time is " + time);
            } 
            else if (command.contains("date")) {
                String date = java.time.LocalDate.now().toString();
                System.out.println("📅 Today's Date: " + date);
                Voice.speak("Today's date is " + date);
            } 
            else if (command.contains("weather")) {
                System.out.print("Enter city: ");
                String city = sc.nextLine();
                String result = Weather.getWeather(city);
                System.out.println("🌤 " + result);
                Voice.speak("Weather info: " + result);
            } 
            else if (command.contains("remind me")) {
                System.out.print("What should I remind you about? ");
                String note = sc.nextLine();
                Reminder.addReminder(note);
                Voice.speak("Reminder added: " + note);
            } 
            else if (command.contains("show reminders")) {
                Reminder.showReminders();
            } 
            else if (command.contains("open youtube")) {
                Utils.openWebsite("https://youtube.com");
                Voice.speak("Opening YouTube");
            } 
            else if (command.contains("open google")) {
                Utils.openWebsite("https://google.com");
                Voice.speak("Opening Google");
            } 
            else if (command.contains("hello")) {
                System.out.println("👋 Hello! How can I help?");
                Voice.speak("Hello! How can I help?");
            } 
            else {
                System.out.println("❓ I don't understand that yet.");
                Voice.speak("I don't understand that yet.");
            }
        }

        sc.close();
    }
}
