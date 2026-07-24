package test;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadConfig {
    Properties properties;

    public ReadConfig() {
        properties = new Properties();
        try {
            FileInputStream file =
                    new FileInputStream("src/main/resources/config.properties");
            properties.load(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String getUrl() {
        return properties.getProperty("url");
    }

    public String getName() {
        return properties.getProperty("name");
    }

    public String getEmail() {
        return properties.getProperty("email");
    }

    public String getCurrentAddress() {
        return properties.getProperty("currentAddress");
    }

    public String getPermanentAddress() {
        return properties.getProperty("permanentAddress");
    }

    // ---- Web Tables fields ----
    public String getFirstName() {
        return properties.getProperty("firstName");
    }

    public String getLastName() {
        return properties.getProperty("lastName");
    }

    public String getTableEmail() {
        return properties.getProperty("tableEmail");
    }

    public String getAge() {
        return properties.getProperty("age");
    }

    public String getSalary() {
        return properties.getProperty("salary");
    }

    public String getDepartment() {
        return properties.getProperty("department");
    }
}