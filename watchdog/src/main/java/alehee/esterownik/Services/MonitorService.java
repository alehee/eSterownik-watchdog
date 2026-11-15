package alehee.esterownik.Services;

import alehee.esterownik.Models.FurnaceConnectorResponse;
import alehee.esterownik.Models.Options.MonitorOptions;
import alehee.esterownik.Connectors.Interfaces.IFurnaceConnector;
import alehee.esterownik.Services.Intefraces.IMonitor;
import alehee.esterownik.Services.Intefraces.INotifier;
import alehee.esterownik.Validators.AttributeRangeValidator;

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
        FurnaceConnectorResponse response = _connector.getResponse();
        System.out.println("Furnace connector response: " + response);

        checkFurnaceTemp(response.getFurnaceTemperature());
        checkExhaustTemp(response.getExhaustTemperature());
    }

    private void checkFurnaceTemp(Double value) {
        if (!AttributeRangeValidator.isInRange(_options.getFurnaceTempRange(), value)) {
            _notifier.notify("Furnace temp range is INVALID: " + value);
            return;
        }
        System.out.println("Furnace temp OK: " + value);
    }

    private void checkExhaustTemp(Double value) {
        if (!AttributeRangeValidator.isInRange(_options.getExhaustTempRange(), value)) {
            _notifier.notify("Exhaust temp range is INVALID: " + value);
            return;
        }
        System.out.println("Exhaust temp OK: " + value);
    }
}
