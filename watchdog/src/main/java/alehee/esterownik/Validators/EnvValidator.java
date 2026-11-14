package alehee.esterownik.Validators;

import java.util.List;

import org.javatuples.Pair;

public final class EnvValidator {
    private static final List<Pair<String, Class<?>>> envVars = List.of(
            Pair.with("FURNACE_IP", String.class),
            Pair.with("FURNACE_USERNAME", String.class),
            Pair.with("FURNACE_PASSWORD", String.class),
            Pair.with("FURNACE_EXHAUST_TEMP_LOW", Double.class)
    );

    public static boolean validate() {
        boolean valid = true;

        for (Pair<String, Class<?>> envVar : envVars) {
            String name = envVar.getValue0();
            Class<?> type = envVar.getValue1();
            String value = System.getenv(name);

            if (value == null || value.isBlank()) {
                System.out.println(name + " is not set");
                valid = false;
                continue;
            }

            if (!isOfType(value, type)) {
                System.out.println(name + " is not a valid " + type.getSimpleName() + ": " + value);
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
