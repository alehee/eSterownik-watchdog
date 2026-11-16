package alehee.esterownik.Services;

import alehee.esterownik.Services.Intefraces.INotifier;
import okhttp3.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

public class NtfyService implements INotifier {
    private final static Logger logger = LoggerFactory.getLogger(NtfyService.class);

    private static final OkHttpClient CLIENT = new OkHttpClient();
    private String topic;

    public NtfyService() {
        this.topic = System.getenv("NTFY_TOPIC");

        if (topic == null || topic.trim().isEmpty()) {
            this.topic = null;
            logger.warn("NtfyService: NTFY_TOPIC is not set. Skipping NTFY_SERVICE.");
        }
        else {
            logger.info("NtfyService: NTFY_TOPIC is set to {}", topic);
        }
    }

    @Override
    public void notify(String message) {
        logger.info("NtfyService:message: {}", message);
        try {
            publishNfty(message);
        } catch (Exception e) {
            logger.error("NtfyService: NTFY_SERVICE publish failed", e);
        }
    }

    private void publishNfty(String message) throws IOException {
        RequestBody body = RequestBody.create(message, MediaType.parse("text/plain"));

        Request request = new Request.Builder()
                .url("https://ntfy.sh/" + topic)
                .method("POST", body)
                .header("Content-Type", "text/plain")
                .build();

        CLIENT.newCall(request).execute();
    }
}
