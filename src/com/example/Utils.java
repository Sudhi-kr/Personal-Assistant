package com.example;

import java.awt.Desktop;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

public class Utils {

    public static void openWebsite(String url) {
        try {
            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().browse(new URI(url));
            } else {
                System.out.println("Desktop not supported. Open manually: " + url);
            }
        } catch (IOException | URISyntaxException | SecurityException e) {
            e.printStackTrace();
        }
    }

    public static void openApp(String app) {
        try {
            ProcessBuilder pb = new ProcessBuilder(app.split(" "));
            pb.start();
        } catch (IOException | SecurityException e) {
            e.printStackTrace();
        }
    }
}

