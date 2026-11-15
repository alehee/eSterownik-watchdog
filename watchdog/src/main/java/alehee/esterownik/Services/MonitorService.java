package alehee.esterownik.Services;

import alehee.esterownik.Models.FurnaceConnectorResponse;
import alehee.esterownik.Models.Options.MonitorOptions;
import alehee.esterownik.Connectors.Interfaces.IFurnaceConnector;
import alehee.esterownik.Services.Intefraces.IMonitor;
import alehee.esterownik.Services.Intefraces.INotifier;
import alehee.esterownik.Validators.AttributeRangeValidator;

import java.time.Instant;

public class MonitorService implements IMonitor {
    private final IFurnaceConnector _connector;
    private final INotifier _notifier;
    private final MonitorOptions _options;

    public MonitorService(IFurnaceConnector connector, INotifier notifier) {
        this._connector = connector;
        this._notifier = notifier;

        this._options = new MonitorOptions();
        this._options.loadFurnaceTempRange();
        this._options.loadExhaustTempRange();
    }

    public void monitor() {
        System.out.println(" -> Monitor:start: " + Instant.now().toString());

        FurnaceConnectorResponse response = _connector.getResponse();

        if (response == null) {
            _notifier.notify("Furnace connector response is null");
            throw new RuntimeException("Furnace connector response is null");
        }

        boolean isIssued = false;
        if (!AttributeRangeValidator.isInRange(_options.getFurnaceTempRange(), response.getFurnaceTemperature())) {
            isIssued = true;
        }
        if (!isIssued && !AttributeRangeValidator.isInRange(_options.getExhaustTempRange(), response.getExhaustTemperature())) {
            isIssued = true;
        }

        if (isIssued) {
            _notifier.notify("Temperatury pieca -> " + response.toString("pl"));
        }
        System.out.println(" -> Monitor: " + response.toString("pl"));
    }
}
