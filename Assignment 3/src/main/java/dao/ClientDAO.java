package dao;

import connection.ConnectionFactory;
import model.Client;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object (DAO) for Client.
 * Handles all database interactions related to clients.
 */
public class ClientDAO {

	/**
	 * Retrieves all clients from the database.
	 *
	 * @return a List of Client objects representing all clients.
	 */
	public List<Client> findAll() {
		List<Client> clients = new ArrayList<>();
		String query = "SELECT * FROM clients";

		try (Connection conn = ConnectionFactory.getConnection();
			 Statement stmt = conn.createStatement();
			 ResultSet rs = stmt.executeQuery(query)) {

			while (rs.next()) {
				clients.add(mapResultSetToClient(rs));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return clients;
	}

	/**
	 * Finds a client by their unique ID.
	 *
	 * @param id the ID of the client to find.
	 * @return a Client object if found; otherwise, null.
	 */
	public Client findById(int id) {
		String query = "SELECT * FROM clients WHERE id = ?";

		try (Connection conn = ConnectionFactory.getConnection();
			 PreparedStatement stmt = conn.prepareStatement(query)) {

			stmt.setInt(1, id);

			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					return mapResultSetToClient(rs);
				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return null;
	}

	/**
	 * Inserts a new client into the database.
	 *
	 * @param client the Client object to insert.
	 * @return true if the insertion was successful; false otherwise.
	 */
	public boolean insert(Client client) {
		String query = "INSERT INTO clients (name, address, email, age) VALUES (?, ?, ?, ?)";

		try (Connection conn = ConnectionFactory.getConnection();
			 PreparedStatement stmt = conn.prepareStatement(query)) {

			stmt.setString(1, client.getName());
			stmt.setString(2, client.getAddress());
			stmt.setString(3, client.getEmail());
			stmt.setInt(4, client.getAge());

			return stmt.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

	/**
	 * Updates an existing client in the database.
	 *
	 * @param client the Client object with updated information.
	 * @return true if the update was successful; false otherwise.
	 */
	public boolean update(Client client) {
		String query = "UPDATE clients SET name = ?, address = ?, email = ?, age = ? WHERE id = ?";

		try (Connection conn = ConnectionFactory.getConnection();
			 PreparedStatement stmt = conn.prepareStatement(query)) {

			stmt.setString(1, client.getName());
			stmt.setString(2, client.getAddress());
			stmt.setString(3, client.getEmail());
			stmt.setInt(4, client.getAge());
			stmt.setInt(5, client.getId());

			return stmt.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

	/**
	 * Deletes a client from the database by their ID.
	 *
	 * @param id the ID of the client to delete.
	 * @return true if the deletion was successful; false otherwise.
	 */
	public boolean delete(int id) {
		String query = "DELETE FROM clients WHERE id = ?";

		try (Connection conn = ConnectionFactory.getConnection();
			 PreparedStatement stmt = conn.prepareStatement(query)) {

			stmt.setInt(1, id);
			return stmt.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

	/**
	 * Checks whether a given email already exists in the database.
	 *
	 * @param email the email address to check.
	 * @return true if the email exists; false otherwise.
	 */
	public boolean emailExists(String email) {
		String query = "SELECT COUNT(*) FROM clients WHERE email = ?";

		try (Connection conn = ConnectionFactory.getConnection();
			 PreparedStatement stmt = conn.prepareStatement(query)) {

			stmt.setString(1, email);

			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					return rs.getInt(1) > 0;
				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

	/**
	 * Finds a client by their email.
	 *
	 * @param email the email address to search for.
	 * @return Client object if found; otherwise, null.
	 */
	public Client findByEmail(String email) {
		String query = "SELECT * FROM clients WHERE email = ?";

		try (Connection conn = ConnectionFactory.getConnection();
			 PreparedStatement stmt = conn.prepareStatement(query)) {

			stmt.setString(1, email);

			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					return mapResultSetToClient(rs);
				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return null;
	}

	/**
	 * Checks whether a given email already exists in the database.
	 *
	 * @param email the email address to check.
	 * @return true if the email exists; false otherwise.
	 */
	public boolean existsByEmail(String email) {
		String query = "SELECT COUNT(*) FROM clients WHERE email = ?";

		try (Connection conn = ConnectionFactory.getConnection();
			 PreparedStatement stmt = conn.prepareStatement(query)) {

			stmt.setString(1, email);

			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					return rs.getInt(1) > 0;
				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

	/**
	 * Maps the current row of a ResultSet to a Client object.
	 *
	 * @param rs the ResultSet positioned at a row.
	 * @return a Client object with data from the current row.
	 * @throws SQLException if a database access error occurs.
	 */
	private Client mapResultSetToClient(ResultSet rs) throws SQLException {
		return new Client(
				rs.getInt("id"),
				rs.getString("name"),
				rs.getString("address"),
				rs.getString("email"),
				rs.getInt("age")
		);
	}
}
