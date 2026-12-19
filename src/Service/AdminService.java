package Service;

import Model.Student;
import Model.Teacher;

public class AdminService {
    public static void adminDashboard()
    {
        System.out.println("--------------------------- STUDENTS ---------------------------");
        System.out.println();
        System.out.println("Total Students:      \n" + Student.getStudentCount());
        System.out.println();
        System.out.println("-------------------------- TEACHERS -----------------------------");
        System.out.println();
        System.out.println("Total Teachers:      \n" + Teacher.getTeacherCount());
    }
}
