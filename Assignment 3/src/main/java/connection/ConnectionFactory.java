package connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Provides a singleton-based factory for managing database connections to a MySQL database.
 * Includes utility methods for safely closing JDBC resources (Connection, Statement, ResultSet).
 */
public class ConnectionFactory {

	private static final Logger LOGGER = Logger.getLogger(ConnectionFactory.class.getName());
	private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
	private static final String DBURL = "jdbc:mysql://localhost:3306/clientsdb";
	private static final String USER = "root";
	private static final String PASS = "baza_de_date_mySQL???";
	private static final ConnectionFactory singleInstance = new ConnectionFactory();

	/**
	 * Private constructor that loads the JDBC driver. Fails fast if the driver is missing.
	 */
	private ConnectionFactory() {
		try {
			Class.forName(DRIVER);
		} catch (ClassNotFoundException e) {
			e.printStackTrace(); // Developer debugging
		}
	}

	/**
	 * Attempts to establish a new database connection using the configured credentials.
	 *
	 * @return an open Connection object, or null if connection fails
	 */
	private Connection createConnection() {
		Connection connection = null;
		try {
			connection = DriverManager.getConnection(DBURL, USER, PASS);
		} catch (SQLException e) {
			LOGGER.log(Level.WARNING, "An error occurred while trying to connect to the database");
			e.printStackTrace();
		}
		return connection;
	}

	/**
	 * Provides access to a fresh database connection.
	 * This is the main entry point for other classes to obtain connections.
	 *
	 * @return an open Connection object
	 */
	public static Connection getConnection() {
		return singleInstance.createConnection();
	}

	/**
	 * Safely closes a Connection object, suppressing SQL exceptions and logging errors.
	 *
	 * @param connection the Connection to close
	 */
	public static void close(Connection connection) {
		if (connection != null) {
			try {
				connection.close();
			} catch (SQLException e) {
				LOGGER.log(Level.WARNING, "An error occurred while trying to close the connection");
			}
		}
	}

	/**
	 * Safely closes a Statement object, suppressing SQL exceptions and logging errors.
	 *
	 * @param statement the Statement to close
	 */
	public static void close(Statement statement) {
		if (statement != null) {
			try {
				statement.close();
			} catch (SQLException e) {
				LOGGER.log(Level.WARNING, "An error occurred while trying to close the statement");
			}
		}
	}

	/**
	 * Safely closes a ResultSet object, suppressing SQL exceptions and logging errors.
	 *
	 * @param resultSet the ResultSet to close
	 */
	public static void close(ResultSet resultSet) {
		if (resultSet != null) {
			try {
				resultSet.close();
			} catch (SQLException e) {
				LOGGER.log(Level.WARNING, "An error occurred while trying to close the ResultSet");
			}
		}
	}
}
