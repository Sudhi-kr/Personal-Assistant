package com.example;

import java.time.LocalTime;

public class CommandHandler {

    public void execute(String command) {
        if (command == null || command.isEmpty()) return;

        command = command.toLowerCase();

        switch (command) {
            case "open youtube":
                Utils.openWebsite("https://www.youtube.com");
                break;
            case "open google":
                Utils.openWebsite("https://www.google.com");
                break;
            case "what time is it":
                System.out.println("Current time: " + LocalTime.now());
                break;
            case "open calculator":
                Utils.openApp("calc");
                break;
            default:
                System.out.println("Command not recognized.");
        }
    }
}
