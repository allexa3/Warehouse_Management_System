package bll.validators;

import java.util.regex.Pattern;
import model.Client;

public class EmailValidator implements Validator<Client> {

	private static final String EMAIL_PATTERN =
			"^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$";

	private static final Pattern pattern = Pattern.compile(EMAIL_PATTERN);

	@Override
	public void validate(Client client) {
		String email = client.getEmail();
		if (email == null || !pattern.matcher(email).matches()) {
			throw new IllegalArgumentException("Invalid email format.");
		}
	}
}
