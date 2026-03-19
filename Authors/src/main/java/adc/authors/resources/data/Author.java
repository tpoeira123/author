package adc.authors.resources.data;

public class Author {

	private int id;
	private String firstName;
	private String middleName;
	private String lastName;
	private int yearBorn;
	private int yearDeath;
	
	public Author() {
		this.id = 0;
		this.firstName = this.middleName = this.lastName = null;
		this.yearBorn = this.yearDeath = 0;
	}
	
	public Author(String firstName, String lastName, int yearBorn) {
		this.id = 0;
		this.firstName = firstName;
		this.middleName = null;
		this.lastName = lastName;
		this.yearBorn = yearBorn;
		this.yearDeath = 0;
	}
	
	public Author(String firstName, String middleName, String lastName, int yearBorn) {
		this(firstName, lastName, yearBorn);
		this.middleName = middleName;
	}
	
	public Author(String firstName, String lastName, int yearBorn, int yearDeath) {
		this(firstName, lastName, yearBorn);
		this.yearDeath = yearDeath;
	}
	
	public Author(String firstName, String middleName, String lastName, int yearBorn, int yearDeath) {
		this(firstName, middleName, lastName, yearBorn);
		this.yearDeath = yearDeath;
	}
	
	public Author(int id, String firstName, String middleName, String lastName, int yearBorn, int yearDeath) {
		this(firstName, middleName, lastName, yearBorn, yearDeath);
		this.id = id;
	}
	
	public int getId() {
		return id;
	}
	
	public void setId(int id) {
		this.id = id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getMiddleName() {
		return middleName;
	}

	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public int getYearBorn() {
		return yearBorn;
	}

	public void setYearBorn(int yearBorn) {
		this.yearBorn = yearBorn;
	}

	public int getYearDeath() {
		return yearDeath;
	}

	public void setYearDeath(int yearDeath) {
		this.yearDeath = yearDeath;
	}
	
	public static boolean isValid(Author auth) {
		return auth != null &&
				auth.firstName != null && auth.firstName.length() > 0 &&
				auth.lastName != null && auth.lastName.length() > 0 &&
				auth.yearBorn > 0;
	}

	public void update(Author auth) {
		if(auth.firstName != null) this.firstName = auth.firstName;
		if(auth.middleName != null) this.middleName = auth.middleName;
		if(auth.lastName != null) this.lastName = auth.lastName;
		if(auth.yearBorn > 0) this.yearBorn = auth.yearBorn;
		if(auth.yearDeath > 0) this.yearDeath = auth.yearDeath;
	}

	public String getCompleteName() {
		if(this.middleName != null)
			return this.firstName + " " + this.middleName + " " + this.lastName;
		else
			return this.firstName + " " + this.lastName;
	}
}

