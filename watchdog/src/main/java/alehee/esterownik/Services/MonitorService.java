package alehee.esterownik.Services;

import alehee.esterownik.Models.Options.MonitorOptions;
import alehee.esterownik.Services.Intefraces.IMonitor;

public class MonitorService implements IMonitor {
    private static MonitorService instance;
    private MonitorOptions options;

    private MonitorService() {
        // TODO
    }

    public static MonitorService getInstance() {
        if (instance == null) {
            instance = new MonitorService();
        }
        return instance;
    }
}
