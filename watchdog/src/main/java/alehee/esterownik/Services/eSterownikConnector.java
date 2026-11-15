package alehee.esterownik.Services;

import alehee.esterownik.Models.Options.eSterownikOptions;
import alehee.esterownik.Models.Responses.eSterownikResponse;
import alehee.esterownik.Services.Intefraces.IFurnaceConnector;
import okhttp3.Credentials;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;


public final class eSterownikConnector implements IFurnaceConnector {
    private static eSterownikConnector instance;
    private eSterownikOptions options;

    private eSterownikConnector() {
        options = new eSterownikOptions(
                System.getenv("FURNACE_IP"),
                System.getenv("FURNACE_USERNAME"),
                System.getenv("FURNACE_PASSWORD")
        );
    }

    public static eSterownikConnector getInstance() {
        if (instance == null) {
            instance = new eSterownikConnector();
        }
        return instance;
    }

    @Override
    public eSterownikResponse getResponse() {
        OkHttpClient client = new OkHttpClient();
        String credentials = Credentials.basic(options.getUsername(), options.getPassword());

        String REQUEST_GET_DATA = "getregister.cgi?device=0&tkot_value&tcwu_value&tsp_value";

        Request request = new Request.Builder()
                .url("http://" + options.getIpAddress()+ "/" + REQUEST_GET_DATA)
                .header("Accept", "application/json")
                .header("Authorization", credentials)
                .build();

        eSterownikResponse result = null;

        try {
            Response response = client.newCall(request).execute();
            result = XmlParser.XmlToESterownikResponse(response.body().string());
        } catch (Exception e) {
            // TODO add proper logging
            e.printStackTrace();
        }

        return result;
    }
}
