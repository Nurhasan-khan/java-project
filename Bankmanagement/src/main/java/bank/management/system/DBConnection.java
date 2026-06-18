package bank.management.system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;
import java.util.function.Supplier;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/bankSystem";
    private static final String USER_NAME = "root";
    private static final String PASSWORD = "Nurhasan@06";
    private static Properties dbProperties;

    private DBConnection(){
    }
    public static Supplier<Connection> getConnection = () -> {
        try{
            dbProperties = new Properties();
            dbProperties.put("user",USER_NAME);
            dbProperties.put("password",PASSWORD);
            return DriverManager.getConnection(URL,dbProperties);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }finally {
            dbProperties.clear();
        }

    };
}
