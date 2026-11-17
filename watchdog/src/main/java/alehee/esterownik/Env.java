package alehee.esterownik;

import io.github.cdimascio.dotenv.Dotenv;

public class Env {
    public static Dotenv dotenv;

    public static void loadDotenv() {
        dotenv = Dotenv.load();
    }
}
