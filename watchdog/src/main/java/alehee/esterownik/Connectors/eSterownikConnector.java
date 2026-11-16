package alehee.esterownik.Connectors;

import alehee.esterownik.Models.Options.eSterownikOptions;
import alehee.esterownik.Models.FurnaceConnectorResponse;
import alehee.esterownik.Connectors.Interfaces.IFurnaceConnector;
import alehee.esterownik.Services.XmlParserService;
import okhttp3.Credentials;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public final class eSterownikConnector implements IFurnaceConnector {
    private static final Logger logger = LoggerFactory.getLogger(eSterownikConnector.class);
    private static final OkHttpClient CLIENT = new OkHttpClient();
    private static eSterownikConnector _instance;
    private eSterownikOptions _options;

    private eSterownikConnector() {
        _options = new eSterownikOptions(
                System.getenv("FURNACE_IP"),
                System.getenv("FURNACE_USERNAME"),
                System.getenv("FURNACE_PASSWORD")
        );

        logger.info("eSterownikConnector:IpConfig: {}", _options.getIpAddress());
    }

    public static eSterownikConnector getInstance() {
        if (_instance == null) {
            _instance = new eSterownikConnector();
        }
        return _instance;
    }

    @Override
    public FurnaceConnectorResponse getResponse() {
        String credentials = Credentials.basic(_options.getUsername(), _options.getPassword());

        String REQUEST_GET_DATA = "getregister.cgi?device=0&tkot_value&tcwu_value&tsp_value";

        Request request = new Request.Builder()
                .url("http://" + _options.getIpAddress()+ "/" + REQUEST_GET_DATA)
                .header("Accept", "application/json")
                .header("Authorization", credentials)
                .build();

        try (Response response = CLIENT.newCall(request).execute()) {
            return XmlParserService.XmlToESterownikResponse(response.body().string());
        } catch (Exception e) {
            logger.error("eSterownikConnector: getResponse failed", e);
            return null;
        }
    }
}
