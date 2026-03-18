package bll.validators;

import dao.ClientDAO;
import model.Client;

/**
 * Validates that the email is unique among all clients,
 * except for the current client being updated.
 */
public class UniqueEmailValidator implements Validator<Client> {

    private final ClientDAO clientDAO;

    public UniqueEmailValidator(ClientDAO clientDAO) {
        this.clientDAO = clientDAO;
    }

    @Override
    public void validate(Client client) {
        Client existingClient = clientDAO.findByEmail(client.getEmail());

        if (existingClient != null) {
            // Allow the same email if it's for the same client (during update)
            if (client.getId() != existingClient.getId()) {
                throw new IllegalArgumentException("Email is already used by another client.");
            }
        }
    }
}
