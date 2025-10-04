import java.awt.Desktop;
import java.net.URI;

public class Utils {
    public static void openWebsite(String url) {
        try {
            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().browse(new URI(url));
                System.out.println("🌐 Opening: " + url);
            } else {
                System.out.println("⚠️ Desktop not supported.");
            }
        } catch (Exception e) {
            System.out.println("❌ Failed to open website: " + e.getMessage());
        }
    }
}
