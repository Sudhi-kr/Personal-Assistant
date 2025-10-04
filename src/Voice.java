import com.sun.speech.freetts.VoiceManager;

public class Voice {
    private static final String VOICENAME = "kevin16";

    public static void speak(String text) {
        VoiceManager vm = VoiceManager.getInstance();
        com.sun.speech.freetts.Voice voice = vm.getVoice(VOICENAME);

        if (voice != null) {
            voice.allocate();
            voice.speak(text);
            voice.deallocate();
        } else {
            System.out.println("⚠️ Voice not found.");
        }
    }
}
