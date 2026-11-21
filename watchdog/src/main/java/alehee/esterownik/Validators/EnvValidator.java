package alehee.esterownik.Validators;

import java.util.List;

import alehee.esterownik.Env;
import org.javatuples.Triplet;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class EnvValidator {
    private static final Logger logger = LoggerFactory.getLogger(EnvValidator.class);

    // Triplet: var_name, type, is_required
    private static final List<Triplet<String, Class<?>, Boolean>> envVars = List.of(
            Triplet.with("INTERVAL_MINUTES", Integer.class, true),
            Triplet.with("LANGUAGE", String.class, false),

            Triplet.with("FURNACE_IP", String.class, true),
            Triplet.with("FURNACE_USERNAME", String.class, true),
            Triplet.with("FURNACE_PASSWORD", String.class, true),

            Triplet.with("FURNACE_TEMP_LOW", Double.class, false),
            Triplet.with("FURNACE_TEMP_HIGH", Double.class, false),
            Triplet.with("FURNACE_EXHAUST_TEMP_LOW", Double.class, false),
            Triplet.with("FURNACE_EXHAUST_TEMP_HIGH", Double.class, false),

            Triplet.with("NOTIFY_HEARTBEAT_ENABLED", Boolean.class, false),

            Triplet.with("NTFY_TOPIC", String.class, false)
    );

    public static boolean validate() {
        boolean valid = true;

        for (Triplet<String, Class<?>, Boolean> envVar : envVars) {
            String name = envVar.getValue0();
            Class<?> type = envVar.getValue1();
            String value = Env.dotenv.get(name);

            // Not required and empty
            if (!envVar.getValue2() && (value == null || value.isBlank())) {
                continue;
            }

            if (envVar.getValue2() && (value == null || value.isBlank())) {
                logger.warn("{} is not set",  name);
                valid = false;
                continue;
            }

            if (!isOfType(value, type)) {
                logger.warn("{} is not a valid {}: {}", name, type.getSimpleName(), value);
                valid = false;
            }
        }

        return valid;
    }

    private static boolean isOfType(String value, Class<?> type) {
        try {
            if (type == String.class) {
                return true;
            } else if (type == Double.class) {
                Double.parseDouble(value);
            } else if (type == Integer.class) {
                Integer.parseInt(value);
            } else if (type == Boolean.class) {
                return value.equalsIgnoreCase("true") || value.equalsIgnoreCase("false");
            } else {
                return false;
            }
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
