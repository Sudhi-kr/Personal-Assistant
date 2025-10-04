package com.example;

import edu.cmu.sphinx.api.Configuration;
import edu.cmu.sphinx.api.LiveSpeechRecognizer;
import edu.cmu.sphinx.api.SpeechResult;

public class VoiceAssistant {

    public static void main(String[] args) {
        try {
            Configuration configuration = new Configuration();

            // Set path to acoustic model.
            configuration.setAcousticModelPath("file:C:/PersonalAssistant/models/en-us/cmusphinx-en-us-5.2");
           // Set path to dictionary.
            configuration.setDictionaryPath("file:C:/PersonalAssistant/models/en-us/cmudict-en-us.dict");

            // Set path to language model.
            configuration.setLanguageModelPath("file:C:/PersonalAssistant/models/en-us/en-us.lm.bin");

            LiveSpeechRecognizer recognizer = new LiveSpeechRecognizer(configuration);
            recognizer.startRecognition(true);

            System.out.println("Say something...");

            SpeechResult result;
            while ((result = recognizer.getResult()) != null) {
                System.out.format("You said: %s\n", result.getHypothesis());
            }
            recognizer.stopRecognition();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
