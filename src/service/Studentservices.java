package service;
import java.util.ArrayList;
import java.util.Scanner;
import model.Main;
public class Studentservices {
	ArrayList<Main> list=new ArrayList<>();
	Scanner s=new Scanner(System.in);
	public void addStudent()
	{
		System.out.println("enter id:");
		int id=s.nextInt();
		s.nextLine();
		System.out.println("enter name:"); 
		String name=s.nextLine();
		System.out.println("enter age:");
		int age=s.nextInt();
		Main st=new Main(id,name,age);
		list.add(st);
		System.out.println("Student add successfully");
	}
	public void ViewStudent()
	{
		if(list.isEmpty()) {
			System.out.println("no student found");
			return;
		}
		for(Main st:list)
		{
			st.display();
		}
	}
	public void updatestudent()
	{
		int id=s.nextInt();
		boolean found=false;
		for(Main st:list)
		{
			if(st.getId()==id)
			{
				s.nextLine();
				System.out.println("enter the new name:");
				String name=s.nextLine();
				System.out.println("enter your age:");
				int age=s.nextInt();
				st.setName(name);
				st.setAge(age);
				System.out.println("Student update successfully");
				found = true;
			}
		}
		if(!found)
		{
			System.out.println("student not found");
		}
	}
	public void deletestudent()
	{
		System.out.println("enter the student id to delete:");
		int id=s.nextInt();
		boolean found=false;
		for(Main st:list)
		{
			if(st.getId()==id)
			{
				list.remove(st);
				System.out.println("student delete successfully");
				found = true;
				break;
			}
		}
		if(!found)
		{
			System.out.println("student not found");
		}
	}

}
