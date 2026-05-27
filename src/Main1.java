import java.util.*;
import service.Studentservices;
import user.Admin;
import user.Normaluser;

public class Main1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Studentservices ss = new Studentservices();

        int choice;

        do {

            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Admin");
            System.out.println("2. Normal User");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch(choice) {

                case 1:

                    Admin a = new Admin("sravani");
                    a.role();

                    int ch;

                    do {

                        System.out.println("\n--- Admin Menu ---");
                        System.out.println("1. Add Student");
                        System.out.println("2. View Student");
                        System.out.println("3. Update Student");
                        System.out.println("4. Delete Student");
                        System.out.println("5. Back");

                        System.out.print("Enter choice: ");
                        ch = sc.nextInt();

                        switch(ch) {

                            case 1:
                                ss.addStudent();
                                break;

                            case 2:
                                ss.ViewStudent();
                                break;

                            case 3:
                                ss.updatestudent();
                                break;

                            case 4:
                                ss.deletestudent();
                                break;

                            case 5:
                                System.out.println("Going Back...");
                                break;

                            default:
                                System.out.println("Invalid Choice");
                        }

                    } while(ch != 5);

                    break;

                case 2:

                    Normaluser n = new Normaluser("User");
                    n.role();

                    ss.ViewStudent();

                    break;

                case 3:

                    System.out.println("Thank You");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }       } while(choice != 3);

        sc.close();
    }
}