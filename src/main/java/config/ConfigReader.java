package config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties;

    public  static String get(String key){
        if (properties == null){
            properties = new Properties();
            try (FileInputStream input = new FileInputStream("src/main/resources/config.properties")){
                properties.load(input);
            }catch (IOException e){
                throw new RuntimeException("Error al Cargar",e);
            }
        }
        return  properties.getProperty(key);
    }
}
