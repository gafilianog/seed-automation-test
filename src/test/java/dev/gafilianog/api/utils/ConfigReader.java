package dev.gafilianog.api.utils;

/*
 * @author Gafiliano Gapili
 * @created 07/06/2026 - 09.46
 * @project seed-automation-test
 */


import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static final Properties properties = new Properties();

    static {
        // in case want to support different env. I know this only takehome test, but... well
        // mvn test -Denv=test      # loads config-test.properties
        // mvn test                # defaults to test
        String env = System.getProperty("env", "test");
        String fileName = "config-" + env + ".properties";

        try (InputStream input = ConfigReader.class
            .getClassLoader()
            .getResourceAsStream(fileName)) {
            if (input == null) throw new RuntimeException(fileName + " not found");
            properties.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load " + fileName, e);
        }
    }

    public static String get(String key) {
        String value = properties.getProperty(key);
        if (value == null) throw new RuntimeException("Property not found: " + key);
        return value;
    }
}
