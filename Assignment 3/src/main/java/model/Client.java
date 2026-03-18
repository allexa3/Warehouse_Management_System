package model;

/**
 * Client model class representing a client in the system
 */
public class Client {
	private int id;
	private String name;
	private String address;
	private String email;
	private int age;

	/**
	 * Default constructor
	 */
	public Client() {
	}

	/**
	 * Constructor with fields except id
	 * @param name client name
	 * @param address client address
	 * @param email client email
	 * @param age client age
	 */
	public Client(String name, String address, String email, int age) {
		this.name = name;
		this.address = address;
		this.email = email;
		this.age = age;
	}

	/**
	 * Full constructor
	 * @param id client id
	 * @param name client name
	 * @param address client address
	 * @param email client email
	 * @param age client age
	 */
	public Client(int id, String name, String address, String email, int age) {
		this.id = id;
		this.name = name;
		this.address = address;
		this.email = email;
		this.age = age;
	}

	/**
	 * Get client id
	 * @return client id
	 */
	public int getId() {
		return id;
	}

	/**
	 * Set client id
	 * @param id client id
	 */
	public void setId(int id) {
		this.id = id;
	}

	/**
	 * Get client name
	 * @return client name
	 */
	public String getName() {
		return name;
	}

	/**
	 * Set client name
	 * @param name client name
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * Get client address
	 * @return client address
	 */
	public String getAddress() {
		return address;
	}

	/**
	 * Set client address
	 * @param address client address
	 */
	public void setAddress(String address) {
		this.address = address;
	}

	/**
	 * Get client email
	 * @return client email
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * Set client email
	 * @param email client email
	 */
	public void setEmail(String email) {
		this.email = email;
	}

	/**
	 * Get client age
	 * @return client age
	 */
	public int getAge() {
		return age;
	}

	/**
	 * Set client age
	 * @param age client age
	 */
	public void setAge(int age) {
		this.age = age;
	}

	/**
	 * String representation of client
	 * @return string with client details
	 */
	@Override
	public String toString() {
		return "Client [id=" + id + ", name=" + name + ", address=" + address + ", email=" + email + ", age=" + age + "]";
	}
}