package alehee.esterownik;

import alehee.esterownik.Connectors.eSterownikConnector;
import alehee.esterownik.Services.Intefraces.IMonitor;
import alehee.esterownik.Services.MonitorService;
import alehee.esterownik.Services.NtfyService;
import alehee.esterownik.Validators.EnvValidator;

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

        monitor.monitor();
    }
}