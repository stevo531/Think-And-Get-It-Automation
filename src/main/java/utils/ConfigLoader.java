package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigLoader {

    private static Properties properties;

    public static void setup() {
        properties = new Properties();

        try (FileInputStream fis =
                     new FileInputStream("src/main/resources/config.properties")) {

            properties.load(fis);

        } catch (IOException e) {
            throw new RuntimeException(
                    "Failed to load config.properties", e);
        }
    }

    public static String get(String key) {

        if (properties == null) {
            throw new IllegalStateException(
                    "ConfigLoader.setup() must be called before accessing properties"
            );
        }

        return properties.getProperty(key);
    }
}