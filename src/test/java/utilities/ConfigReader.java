package utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    Properties properties;

    public ConfigReader() throws IOException {

        FileInputStream file = new FileInputStream(
                System.getProperty("user.dir") + "/src/test/resources/config.properties");

        properties = new Properties();

        properties.load(file);
    }

    public String getBrowser() {
        return properties.getProperty("browser");
    }

    public String getEnvironment() {
        return properties.getProperty("environment");
    }

    public int getImplicitWait() {
        return Integer.parseInt(properties.getProperty("implicitWait"));
    }

    public int getExplicitWait() {
        return Integer.parseInt(properties.getProperty("explicitWait"));
    }

    public int getPageLoadTimeout() {
        return Integer.parseInt(properties.getProperty("pageLoadTimeout"));
    }

    public boolean isHeadless() {
        return Boolean.parseBoolean(properties.getProperty("headless"));
    }
}