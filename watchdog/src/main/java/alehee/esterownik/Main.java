package alehee.esterownik;

import alehee.esterownik.Connectors.eSterownikConnector;
import alehee.esterownik.Services.Intefraces.IMonitor;
import alehee.esterownik.Services.MonitorService;
import alehee.esterownik.Services.NtfyService;
import alehee.esterownik.Validators.EnvValidator;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) {
        System.out.println(" ===============================");
        System.out.println(" ===== eSterownik watchdog =====");
        System.out.println(" ===============================");

        if (!EnvValidator.validate()) {
            return;
        }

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
                System.err.println("Monitor execution failed:");
                e.printStackTrace();
            }
        }, 0, Integer.parseInt(System.getenv("INTERVAL_MINUTES")), TimeUnit.MINUTES);
    }
}