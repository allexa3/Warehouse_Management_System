package bll;

import bll.validators.ClientAgeValidator;
import bll.validators.EmailValidator;
import bll.validators.UniqueEmailValidator;
import dao.ClientDAO;
import model.Client;

import java.util.ArrayList;
import java.util.List;

/**
 * Business Logic Layer for Client operations.
 * Validates client data before performing DAO operations.
 */
public class ClientBLL {

	private final ClientDAO clientDAO;
	private final List<bll.validators.Validator<Client>> validators;

	/**
	 * Constructor initializes DAO and all client validators.
	 */
	public ClientBLL() {
		this.clientDAO = new ClientDAO();
		this.validators = new ArrayList<>();
		this.validators.add(new ClientAgeValidator());
		this.validators.add(new EmailValidator());
		this.validators.add(new UniqueEmailValidator(clientDAO));
	}

	/**
	 * Get all clients.
	 */
	public List<Client> findAllClients() {
		return clientDAO.findAll();
	}

	/**
	 * Find client by ID.
	 */
	public Client findClientById(int id) {
		return clientDAO.findById(id);
	}

	/**
	 * Add a new client after validation.
	 */
	public boolean addClient(Client client) {
		validateClient(client);
		return clientDAO.insert(client);
	}

	/**
	 * Update existing client after validation.
	 */
	public boolean updateClient(Client client) {
		validateClient(client);
		return clientDAO.update(client);
	}

	/**
	 * Delete a client by ID.
	 */
	public boolean deleteClient(int id) {
		Client existing = clientDAO.findById(id);
		if (existing == null) {
			return false;
		}
		return clientDAO.delete(id);
	}

	/**
	 * Validate all client fields using all registered validators.
	 */
	private void validateClient(Client client) {
		if (client == null) {
			throw new IllegalArgumentException("Client cannot be null.");
		}

		if (client.getName() == null || client.getName().trim().isEmpty()) {
			throw new IllegalArgumentException("Client name cannot be empty.");
		}

		if (client.getAddress() == null || client.getAddress().trim().isEmpty()) {
			throw new IllegalArgumentException("Client address cannot be empty.");
		}

		if (client.getEmail() == null || client.getEmail().trim().isEmpty()) {
			throw new IllegalArgumentException("Client email cannot be empty.");
		}

		for (bll.validators.Validator<Client> validator : validators) {
			validator.validate(client);
		}
	}
}
