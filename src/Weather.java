import java.net.*;
import java.io.*;

public class Weather {
    private static final String API_KEY = "YOUR_API_KEY_HERE";

    public static String getWeather(String city) {
        String urlString = "https://api.openweathermap.org/data/2.5/weather?q=" 
                + city + "&appid=" + API_KEY + "&units=metric";

        try {
            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                response.append(line);
            }
            br.close();

            return parseWeather(response.toString());
        } catch (Exception e) {
            return "⚠️ Error fetching weather: " + e.getMessage();
        }
    }

    private static String parseWeather(String json) {
        try {
            String temp = json.split("\"temp\":")[1].split(",")[0];
            String desc = json.split("\"description\":\"")[1].split("\"")[0];
            return "Temperature: " + temp + "°C, " + desc;
        } catch (Exception e) {
            return "⚠️ Failed to parse weather data.";
        }
    }
}
