
import java.util.Scanner;

import static Service.StudentService.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("============================================================================");
        System.out.println("                  Welcome to Student Management System                      ");
        System.out.println("============================================================================");

        while(true){
            System.out.println("Select an option:");
            System.out.println("1. Register Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice=input.nextInt();
            switch (choice)
            {
                case 1:
                    registerStudent();
                    break;
                case 2:
                    viewAllStudent();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    System.out.println("Bye, thanks for using!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice");
                    break;
            }


        }


    }
}