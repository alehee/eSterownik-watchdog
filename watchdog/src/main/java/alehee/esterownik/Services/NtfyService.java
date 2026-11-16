package alehee.esterownik.Services;

import alehee.esterownik.Services.Intefraces.INotifier;
import okhttp3.*;

public class NtfyService implements INotifier {
    private static final OkHttpClient CLIENT = new OkHttpClient();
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
        RequestBody body = RequestBody.create(message, MediaType.parse("text/plain"));

        Request request = new Request.Builder()
                .url("https://ntfy.sh/" + topic)
                .method("POST", body)
                .header("Content-Type", "text/plain")
                .build();

        try (Response response = CLIENT.newCall(request).execute()) {
            return;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
