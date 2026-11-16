package alehee.esterownik.Services;

import alehee.esterownik.Services.Intefraces.INotifier;

public class NtfyService implements INotifier {
    private String topic;

    public NtfyService() {
        this.topic = System.getenv("NTFY_TOPIC");

        if (topic == null || topic.trim().isEmpty()) {
            this.topic = null;
            System.out.println(" -> NtfyService: NTFY_TOPIC is not set. Skipping NTFY_SERVICE.");
        }
        else {
            System.out.println(" -> NtfyService: NTFY_TOPIC is set to " + topic);
        }
    }

    @Override
    public void notify(String message) {
        System.out.println(" -> NtfyService:message: " + message);
        try {
            publishNfty(message);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void publishNfty(String message) {
        // TODO
    }
}
