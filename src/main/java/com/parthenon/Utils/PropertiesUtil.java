package com.parthenon.Utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesUtil {
    public static Properties properties = new Properties();
    static FileInputStream file;

    public static Properties loadApplicationProperties() throws IOException {
        file = new FileInputStream("src/test/resources/config/application.properties");
        properties.load(file);
        return properties;
    }

    public static Properties loadFrameworkProperties() throws IOException {
        file = new FileInputStream("src/test/resources/config/framework.properties");
        properties.load(file);
        return properties;
    }

    public static Properties loadUserProperties() throws IOException {
        file = new FileInputStream("src/test/resources/config/user.properties");
        properties.load(file);
        return properties;
    }
}
