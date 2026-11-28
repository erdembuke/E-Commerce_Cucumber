package utilities;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

public final class ConfigReader {

    private static final Properties properties = new Properties();

    // Runs once, when the class is first used
    static {
        load("config/config.properties", true);    // required
        load("config/secrets.properties", false);  // optional (CI provides env variables instead)
    }

    private ConfigReader() {
        // Utility class: only static methods, no instances
    }

    private static void load(String path, boolean required) {
        try (InputStream is = ConfigReader.class.getClassLoader().getResourceAsStream(path)) {
            if (is == null) {
                if (required) {
                    throw new IllegalStateException(path + " not found on classpath");
                }
                return;
            }
            properties.load(new InputStreamReader(is, StandardCharsets.UTF_8));
        } catch (IOException e) {
            throw new UncheckedIOException("Could not read " + path, e);
        }
    }

    /**
     * Resolves a config value in this order:
     * 1. System property  (-Dkey=value)
     * 2. Environment variable (amazon.valid.email -> AMAZON_VALID_EMAIL)
     * 3. config.properties / secrets.properties
     */
    public static String getProperty(String key) {
        String value = System.getProperty(key);
        if (value == null) value = System.getenv(toEnvName(key));
        if (value == null) value = properties.getProperty(key);

        if (value == null || value.isBlank()) {
            throw new IllegalStateException(
                    "Config value not found: '" + key + "'. " +
                            "Add it to config.properties / secrets.properties " +
                            "or define the " + toEnvName(key) + " environment variable.");
        }
        return value.trim();
    }

    // amazon.valid.email -> AMAZON_VALID_EMAIL
    private static String toEnvName(String key) {
        return key.toUpperCase().replace('.', '_');
    }
}