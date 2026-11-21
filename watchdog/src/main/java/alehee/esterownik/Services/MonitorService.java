package alehee.esterownik.Services;

import alehee.esterownik.Enums.FurnaceStatusEnum;
import alehee.esterownik.Enums.LanguageEnum;
import alehee.esterownik.Models.FurnaceConnectorResponse;
import alehee.esterownik.Models.Options.MonitorOptions;
import alehee.esterownik.Connectors.Interfaces.IFurnaceConnector;
import alehee.esterownik.Services.Intefraces.ICache;
import alehee.esterownik.Services.Intefraces.IMonitor;
import alehee.esterownik.Services.Intefraces.INotifier;
import alehee.esterownik.Validators.AttributeRangeValidator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Instant;

public class MonitorService implements IMonitor {
    private final static Logger logger = LoggerFactory.getLogger(MonitorService.class);

    private final IFurnaceConnector _connector;
    private final INotifier _notifier;

    private final ICache _cache;
    private final String CACHE_STATUS_KEY = "MONITOR:LAST_STATUS";

    private final MonitorOptions _options;

    public MonitorService(IFurnaceConnector connector, INotifier notifier) {
        this._connector = connector;
        this._notifier = notifier;
        this._cache = CacheService.getInstance();

        this._options = new MonitorOptions();
        this._options.loadFurnaceTempRange();
        this._options.loadExhaustTempRange();
    }

    @Override
    public void monitor() {
        logger.info("Loop: {}", Instant.now().toString());

        FurnaceConnectorResponse response = _connector.getResponse();

        if (response == null) {
            triggerNotification(
                    MessageLocalizerService.getLocalFurnaceStatusMessage(FurnaceStatusEnum.COMMUNICATION_ERROR),
                    FurnaceStatusEnum.COMMUNICATION_ERROR
            );
            throw new RuntimeException("Furnace connector response is null");
        }

        String heartbeat = response.toString(LanguageEnum.PL);
        boolean isIssued = false;
        if (!AttributeRangeValidator.isInRange(_options.getFurnaceTempRange(), response.getFurnaceTemperature())) {
            isIssued = true;
        }
        if (!isIssued && !AttributeRangeValidator.isInRange(_options.getExhaustTempRange(), response.getExhaustTemperature())) {
            isIssued = true;
        }

        if (isIssued) {
            triggerNotification(
                    MessageLocalizerService.getLocalFurnaceStatusMessage(FurnaceStatusEnum.VALIDATION_UNSUCCESSFUL) + " " + heartbeat,
                    FurnaceStatusEnum.VALIDATION_UNSUCCESSFUL
            );
        }
        else {
            triggerNotification(
                    MessageLocalizerService.getLocalFurnaceStatusMessage(FurnaceStatusEnum.OK) + " " + heartbeat,
                    FurnaceStatusEnum.OK
            );
        }

        logger.info("Response: {}", heartbeat);
        if (_options.getNotifyHeartbeatEnabled()) {
            _notifier.notify(heartbeat);
        }
    }

    private void triggerNotification(String message, FurnaceStatusEnum statusEnum) {
        String lastCall = _cache.tryGetEntry(CACHE_STATUS_KEY);
        FurnaceStatusEnum lastStatus = null;
        if (lastCall != null) {
            lastStatus = FurnaceStatusEnum.valueOf(lastCall);
        }
        if (lastStatus != null && lastStatus.equals(statusEnum)) {
            return;
        }

        if (!(lastStatus == null && statusEnum.equals(FurnaceStatusEnum.OK))) {
            _notifier.notify(message);
        }

        _cache.putEntry(CACHE_STATUS_KEY, statusEnum.toString());
    }
}
