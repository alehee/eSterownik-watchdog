package alehee.esterownik;

import alehee.esterownik.Connectors.eSterownikConnector;
import alehee.esterownik.Services.Intefraces.IMonitor;
import alehee.esterownik.Services.MessageLocalizerService;
import alehee.esterownik.Services.MonitorService;
import alehee.esterownik.Services.NtfyService;
import alehee.esterownik.Validators.EnvValidator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info(" ===============================");
        logger.info(" ===== eSterownik watchdog =====");
        logger.info(" ===============================");

        Env.loadDotenv();

        if (!EnvValidator.validate()) {
            return;
        }

        MessageLocalizerService.loadLanguage();

        IMonitor monitor = new MonitorService(
                eSterownikConnector.getInstance(),
                new NtfyService()
        );

        ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
        Runtime.getRuntime().addShutdownHook(new Thread(scheduler::shutdown));

        scheduler.scheduleWithFixedDelay(() -> {
            try {
                monitor.monitor();
            } catch (Exception e) {
                logger.error("monitor failed", e);
            }
        }, 0, Integer.parseInt(Env.dotenv.get("INTERVAL_MINUTES")), TimeUnit.MINUTES);
    }
}