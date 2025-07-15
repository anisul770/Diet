package diet;


public class Customer {
	
	private String first,last,email,phone;

	public Customer(String firstName, String lastName, String email, String phoneNumber){
		this.first = firstName;
		this.last = lastName;
		this.email = email;
		this.phone = phoneNumber;
	}

	public String getLastName() {
		return last;
	}
	
	public String getFirstName() {
		return first;
	}
	
	public String getEmail() {
		return email;
	}
	
	public String getPhone() {
		return phone;
	}
	
	public void SetEmail(String email) {
		this.email = email;
	}
	
	public void setPhone(String phone) {
		this.phone = phone;
	}
	
	
}
