package main;

public class User {
	 private String name;
	 private String username;
	 private String email;
	 private String password;
	private int ID; 
	
	   //constructor
	   public User(int ID, String name, String email,String username, String password) {
		   		this.ID = ID;
		      this.name = name;
		      this.username = username;
		      this.email = email;
		      this.password =  password;
		   }
	   
	   public int getID() {
		   return ID;
	   }
	   public String getName() {
		   return name;
	   }
	   public String getEmail() {
		   return email;
	   }
	   public String getUsername() {
		   return username;
	   }
	   public String getPassword() {
		   return password;
	   }
}
