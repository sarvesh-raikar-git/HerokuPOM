package utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

    public static String get(String key) {

        Properties prop = new Properties();

        try {
            FileInputStream file = new FileInputStream("src/main/resources/config.properties");
            prop.load(file);
        } catch (Exception e) {
            System.out.println("config.properties file not found");
        }

        return prop.getProperty(key);
    }
}