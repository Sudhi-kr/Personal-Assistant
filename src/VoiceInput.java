import edu.cmu.sphinx.api.Configuration;
import edu.cmu.sphinx.api.LiveSpeechRecognizer;
import edu.cmu.sphinx.api.SpeechResult;

public class VoiceInput {
    public static void listen() throws Exception {
        Configuration config = new Configuration();

        config.setAcousticModelPath("resource:/edu/cmu/sphinx/models/en-us/en-us");
        config.setDictionaryPath("resource:/edu/cmu/sphinx/models/en-us/cmudict-en-us.dict");
        config.setLanguageModelPath("resource:/edu/cmu/sphinx/models/en-us/en-us.lm.bin");

        LiveSpeechRecognizer recognizer = new LiveSpeechRecognizer(config);
        recognizer.startRecognition(true);

        System.out.println("🎤 Speak something...");

        SpeechResult result;
        while ((result = recognizer.getResult()) != null) {
            String command = result.getHypothesis().toLowerCase();
            System.out.println("You said: " + command);

            if (command.contains("time")) {
                Voice.speak("The time is " + java.time.LocalTime.now());
            } else if (command.contains("open youtube")) {
                Utils.openWebsite("https://youtube.com");
                Voice.speak("Opening YouTube");
            } else if (command.contains("exit")) {
                Voice.speak("Goodbye!");
                break;
            }
        }
        recognizer.stopRecognition();
    }
}
