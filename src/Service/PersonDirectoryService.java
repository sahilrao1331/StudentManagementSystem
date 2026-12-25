package Service;

public class PersonDirectoryService {

    public static void viewAllPersons(){
        StudentService.viewAllStudents();
        System.out.println();
        TeacherService.viewAllTeachers();
    }
    public static void searchAnyPersonByName(){
        String name= StudentService.InputUtil.readLine("Enter Name:");
        boolean foundStudent=StudentService.searchStudentByName(name);
        boolean foundTeacher=TeacherService.searchTeacherByName(name);
        if (!foundStudent && !foundTeacher) {
            System.out.println("Person Not Found");
        }
    }
    public static void searchAnyPersonByEmail(){
        String email= StudentService.InputUtil.readLine("Enter Email:");
        boolean foundStudent=StudentService.searchStudentByEmail(email);
        boolean foundTeacher=TeacherService.searchTeacherByEmail(email);
        if (!foundStudent && !foundTeacher) {
            System.out.println("Person Not Found");
        }
    }
    public static void searchAnyPersonById(){
        int personId = StudentService.InputUtil.readInt("Enter ID:");
        int studentId = identifyStudentByPersonID(personId);
        if (studentId != -1) {
            StudentService.searchStudentById(studentId);
            return;
        }
        int teacherId = identifyTeacherByPersonID(personId);
        if (teacherId != -1) {
            TeacherService.searchTeacherById(teacherId);
            return;
        }
        System.out.println("Person Not Found");
    }

    public static int identifyStudentByPersonID(int personId) {
        return StudentService.searchIfStudentExistsWithPersonID(personId);
    }

    public static int identifyTeacherByPersonID(int personId) {
        return TeacherService.searchIfTeacherExistsWithPersonID(personId);
    }

    public static void identifyPerson(){
        int personId = StudentService.InputUtil.readInt("Enter ID:");
        int studentId = identifyStudentByPersonID(personId);
        if (studentId != -1) {
            System.out.println("Person Is Student");
            StudentService.searchStudentById(studentId);
            return;
        }
        int teacherId = identifyTeacherByPersonID(personId);
        if (teacherId != -1) {
            System.out.println("Person Is Teacher");
            TeacherService.searchTeacherById(teacherId);
            return;
        }
        System.out.println("Person Not Found");
    }
}
