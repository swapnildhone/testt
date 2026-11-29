package Api.Payload;

public class User {// user pojo class--pojo-Plain Old Java Objects  json javascript object notation
	int id;
	String username;
	String firstname;
	String lastname;
	String email;
	String password;
	String phone;
	int userststus =0;
	
	
	public void setUsername(String username) {
		this.username = username;
	}
	public String getUsername() {
		return username;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getFirstname() {
		return firstname;
	}
	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}
	public String getLastname() {
		return lastname;
	}
	public void setLastname(String lastname) {
		this.lastname = lastname;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
		//password="Dhone@123";
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public int getUserststus() {
		return userststus;
	}
	public void setUserststus(int userststus) {
		this.userststus = userststus;
	}
	
	
	
	

}
