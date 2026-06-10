package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyFileReader {

    public static Object fetchPropertyFile(String key) throws IOException {

        FileInputStream fis = new FileInputStream("src/test/resources/testconfig.properties");
        Properties prop = new Properties();
        prop.load(fis);
        return prop.get(key);
    }
}
