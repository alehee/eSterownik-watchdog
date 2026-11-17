package alehee.esterownik.Services;

import alehee.esterownik.Enums.FurnaceStatusEnum;
import alehee.esterownik.Enums.LanguageEnum;
import alehee.esterownik.Env;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MessageLocalizerService {
    private static final Logger logger = LoggerFactory.getLogger(MessageLocalizerService.class);

    private static LanguageEnum LANGUAGE = LanguageEnum.EN;

    public static void loadLanguage() {
        String envLanguage = Env.dotenv.get("LANGUAGE", "EN");
        try {
            LANGUAGE = LanguageEnum.valueOf(envLanguage);
            logger.info("LANGUAGE set to {}", LANGUAGE);
        } catch (IllegalArgumentException e) {
            logger.warn("LANGUAGE not recognised: {}, setting to EN", envLanguage);
            LANGUAGE = LanguageEnum.EN;
        }
    }

    public static String getLocalFurnaceStatusMessage(FurnaceStatusEnum furnaceStatusEnum) {
        return switch (LANGUAGE) {
            case PL -> getFurnaceStatusMessagePl(furnaceStatusEnum);
            default -> getFurnaceStatusMessageEn(furnaceStatusEnum);
        };
    }

    private static String getFurnaceStatusMessagePl(FurnaceStatusEnum furnaceStatusEnum) {
        return switch (furnaceStatusEnum) {
            case OK -> "Temperatura pieca w normie ->";
            case VALIDATION_UNSUCCESSFUL -> "Temperatura pieca poza normą ->";
            case COMMUNICATION_ERROR -> "Błąd połączenia monitora z piecem";
            default -> furnaceStatusEnum.toString();
        };
    }

    private static String getFurnaceStatusMessageEn(FurnaceStatusEnum furnaceStatusEnum) {
        return switch (furnaceStatusEnum) {
            case OK -> "Furnace temperature in range ->";
            case VALIDATION_UNSUCCESSFUL -> "Furnace temperature out of range ->";
            case COMMUNICATION_ERROR -> "Error while connecting to furnace";
            default -> furnaceStatusEnum.toString();
        };
    }
}
