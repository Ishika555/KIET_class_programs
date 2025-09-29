// File: propertiesExample.java
package propertiesdemo;

import java.util.*;
import java.io.*;

public class propertiesExample {
    public static void main(String[] args) throws Exception {
        Properties p = new Properties();

        // Add properties
        p.setProperty("username", "admin");
        p.setProperty("password", "1234");

        // Save to a file
        p.store(new FileOutputStream("config.properties"), "App Config");

        // Load from a file
        Properties read = new Properties();
        read.load(new FileInputStream("config.properties"));

        System.out.println("Username: " + read.getProperty("username"));
        System.out.println("Password: " + read.getProperty("password"));
    }
}
