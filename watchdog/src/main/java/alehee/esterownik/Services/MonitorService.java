package alehee.esterownik.Services;

import alehee.esterownik.Models.Options.MonitorOptions;
import alehee.esterownik.Services.Intefraces.IFurnaceConnector;
import alehee.esterownik.Services.Intefraces.IMonitor;
import alehee.esterownik.Services.Intefraces.INotifier;

public class MonitorService implements IMonitor {
    private IFurnaceConnector _connector;
    private INotifier _notifier;
    private MonitorOptions _options;

    public MonitorService(IFurnaceConnector connector, INotifier notifier) {
        this._connector = connector;
        this._notifier = notifier;

        this._options = new MonitorOptions();
        this._options.loadFurnaceTempRange();
        this._options.loadExhaustTempRange();
    }

    public void monitor() {
        // Implement monitoring logic here
    }
}
