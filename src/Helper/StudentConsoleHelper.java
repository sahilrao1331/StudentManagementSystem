package Helper;
import static Service.StudentService.*;

public class StudentConsoleHelper {
    public static void studentDashboard(){
        System.out.println();
        System.out.println("============================================================================");
        System.out.println("                       Student Management Dashboard                         ");
        System.out.println("============================================================================");

        while(true){
            System.out.println("Select an option:");
            System.out.println("1. Register Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student By Id");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Search Student By name");
            System.out.println("7. Student By Status");
            System.out.println("8. Add Student Address");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");
            int choice= InputUtil.input.nextInt();
            switch (choice)
            {
                case 1:
                    registerStudent();
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    searchStudentByRollNo();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    searchStudentByName();
                    break;
                case 7:
                    studentByStatus();
                    break;
                case 8:
                    addStudentAddress();
                    break;
                case 9:
                    System.out.println("Bye, thanks for using!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice");
                    break;
            }
        }
    }
}
