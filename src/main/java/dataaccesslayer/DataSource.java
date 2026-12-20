package dataaccesslayer;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * DataSource – Singleton class for managing database connections.
 * 
 * Reads connection info from database.properties and
 * provides a reusable getConnection() method.
 *
 * Example of database.properties:
 * 
 * db.url=jdbc:mysql://localhost:3306/evontario
 * db.user=YOUR_MYSQL_USER
 * db.password=YOUR_LOCAL_PASSWORD
 * 
 *
 * @author Hasan Alzangana
 * @version 1.0
 */
public class DataSource {

    private static DataSource instance;
    private String url;
    private String username;
    private String password;

      /**
     * Private constructor – loads DB configuration and initializes JDBC driver.
     */
    
    private DataSource() {
        try {
            // Load the properties file from resources
            Properties props = new Properties();
            InputStream in = getClass().getClassLoader().getResourceAsStream("database.properties");
            if (in == null) {
                throw new IllegalStateException("database.properties not found on classpath (put it in src/main/resources)");
            }
            props.load(in);

            // Read values
            url = props.getProperty("db.url");
            username = props.getProperty("db.user");
            password = props.getProperty("db.password");

            // Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to initialize DataSource: " + e.getMessage());
        }
    }

       /**
     * Returns the single shared instance of the {@code DataSource} class.
     * 
     * Implements the Singleton design pattern — ensures that only one
     * instance of this class exists throughout the application. If the
     * instance has not yet been created, this method will initialize it.
     *
     * @return The singleton {@code DataSource} instance used to obtain
     *         database connections.
     */
    public static DataSource getInstance() {
        if (instance == null) {
            instance = new DataSource();
        }
        return instance;
    }

    /**
     * Creates and returns a new {@link Connection} to the database.
     * 
     * The connection details (URL, username, password) are read from the
     * {@code database.properties} file when the {@code DataSource} is
     * initialized.
     *
     * @return A new {@link java.sql.Connection} object connected to the
     *         configured database.
     * @throws SQLException If a database access error occurs, or if the
     *         connection parameters are invalid.
     */
    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }

}
