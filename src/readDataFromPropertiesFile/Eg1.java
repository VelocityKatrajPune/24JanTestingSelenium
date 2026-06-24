package readDataFromPropertiesFile;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class Eg1 {
    public static void main(String[] args) throws IOException {
        // locate file using FileInputStream
        FileInputStream myFile= new FileInputStream("C:\\Users\\yogendra\\IdeaProjects\\24JanTestingSelenium\\application.properties");
        FileInputStream myFileNew= new FileInputStream("C:\\Users\\yogendra\\IdeaProjects\\24JanTestingSelenium\\test.properties");
        //create an object of Properties class
        Properties properties= new Properties();

        //load file using properties object
        properties.load(myFile);

        //read data
        String applicationUrl = properties.getProperty("url");
        System.out.println("application url is "+applicationUrl);

        //env
        String applicationEnv = properties.getProperty("env");
        System.out.println("application environment is "+applicationEnv);

    }
}
