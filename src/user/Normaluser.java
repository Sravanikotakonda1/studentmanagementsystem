package user;

public class Normaluser extends Person {

	public Normaluser(String username) {
		super(username);
		// TODO Auto-generated constructor stub
	}
	@Override
	public void role()
	{
		System.out.println("welcomr user:"+ username);
	}
	

}
