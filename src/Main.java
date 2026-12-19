import static Service.StudentService.*;
import static Helper.StudentConsoleHelper.*;
import static Helper.TeacherConsoleHelper.*;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        System.out.println("============================================================================");
        System.out.println("                  Welcome to Student Management System                      ");
        System.out.println("============================================================================");

        while(true){
            System.out.println("Select an option:");
            System.out.println("1. Student Management");
            System.out.println("2. Teacher Management");
            System.out.println("3. Person Directory");
            System.out.println("4. Admin Dashboard");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice= InputUtil.input.nextInt();
            switch (choice)
            {
                case 1:
                    studentDashboard();
                    break;
                case 2:
                    teacherDashboard();
                    break;
                case 3:
                    searchStudentByName();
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