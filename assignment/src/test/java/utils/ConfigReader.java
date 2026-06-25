package utils;


import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

    static Properties prop;

public static void loadProperties(){
    try{

    FileInputStream file =new FileInputStream("src/main/resources/config.properties");
    prop = new Properties();
    prop.load(file);
    }catch(Exception e){
     e.printStackTrace();
    }

    }
public static String getValue(String key){
   return prop.getProperty(key);

    }

}
    

