package Utility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ConfigDataProvider {

    public static Properties prop;
    public ConfigDataProvider() throws IOException {
        String FilePath = "C:\\Users\\Admin\\Desktop\\Docker Project\\OpenCart\\src\\main\\Config\\config.properties";
        FileInputStream fis = new FileInputStream(FilePath);

         prop = new Properties();
        prop.load(fis);


    }

    public String getBaseUrl(String Key)
    {
            return prop.getProperty(Key);
    }





}
