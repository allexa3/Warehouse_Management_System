package bll.validators;

import model.Client;

public class ClientAgeValidator implements Validator<Client> {
	private static final int MIN_AGE = 18;

	public void validate(Client t) {
		if (t.getAge() < MIN_AGE) {
			throw new IllegalArgumentException("The Client must be at least 18 years old!");
		}
	}
}
