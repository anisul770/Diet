package diet;


public class Customer {
	private String first,last,email,phone;	

	public Customer(String firstName, String lastName, String email, String phoneNumber){
		this.email = email;
		this.first = firstName;
		this.last = lastName;
		this.phone = phoneNumber;
	}
	
	public String getName(){
		return first+" "+last;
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
	
	@Override
	public String toString(){
		return first+" "+last;
	}
	
}
