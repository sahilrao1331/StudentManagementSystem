package Helper;

import static Service.TeacherService.*;
import Service.StudentService;

public class TeacherConsoleHelper {
    public static void teacherDashboard() {
        System.out.println();
        System.out.println("============================================================================");
        System.out.println("                       Teacher Management Dashboard                         ");
        System.out.println("============================================================================");

        while (true) {
            System.out.println("Select an option:");
            System.out.println("1. Register Teacher");
            System.out.println("2. View All Teachers");
            System.out.println("3. Search Teacher By ID");
            System.out.println("4. Update Teacher");
            System.out.println("5. Delete Teacher");
            System.out.println("6. View Complete Teacher Profile");
            System.out.println("7. View Active and Inactive Teachers");
            System.out.println("8. Search Teachers By Name");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");
            int choice = StudentService.InputUtil.input.nextInt();

            switch (choice) {
                case 1:
                    registerTeacher();
                    break;
                case 2:
                    viewAllTeachers();
                    break;
                case 3:
                    searchTeacherById();
                    break;
                case 4:
                    updateTeacher();
                    break;
                case 5:
                    deleteTeacher();
                    break;
                case 6:
                    viewTeacherProfile();
                    break;
                case 7:
                    viewTeachersByStatus();
                    break;
                case 8:
                    searchTeachersByName();
                    break;
                case 9:
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
