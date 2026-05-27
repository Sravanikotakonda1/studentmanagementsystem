package user;

public class Admin extends Person {
	protected String username;

	public Admin(String username) {
		super(username);
		this.username = username;
		// TODO Auto-generated constructor stub
	}
	public void role()
	{
		System.out.println("admin:"+ username);
	}
	
	
}
