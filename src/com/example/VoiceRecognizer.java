package com.example;

import edu.cmu.sphinx.api.Configuration;
import edu.cmu.sphinx.api.LiveSpeechRecognizer;
import edu.cmu.sphinx.api.SpeechResult;

public class VoiceRecognizer {

    public void startListening() {
        try {
            Configuration configuration = new Configuration();

            // Update these paths according to where you placed your models
            configuration.setAcousticModelPath("file:models/en-us/cmusphinx-en-us-5.2");
            configuration.setDictionaryPath("file:models/en-us/cmudict-en-us.dict");
            configuration.setLanguageModelPath("file:models/en-us/en-us.lm.bin");

            LiveSpeechRecognizer recognizer = new LiveSpeechRecognizer(configuration);
            recognizer.startRecognition(true);

            System.out.println("Listening for commands...");

            SpeechResult result;
            CommandHandler handler = new CommandHandler();

            while ((result = recognizer.getResult()) != null) {
                String command = result.getHypothesis();
                System.out.println("You said: " + command);
                handler.execute(command);
            }

            recognizer.stopRecognition();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
