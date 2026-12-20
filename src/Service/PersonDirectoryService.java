package Service;

public class PersonDirectoryService {

    public static void viewAllPersons(){
        StudentService.viewAllStudents();
        System.out.println();
        TeacherService.viewAllTeachers();
    }
    public static void searchAnyPersonByName(){
        System.out.print("Enter Name: ");
        StudentService.InputUtil.input.nextLine();
        String name= StudentService.InputUtil.input.nextLine();
        boolean foundStudent=StudentService.searchStudentByName(name);
        boolean foundTeacher=TeacherService.searchTeacherByName(name);
        if (!foundStudent && !foundTeacher) {
            System.out.println("Person Not Found");
        }
    }
    public static void searchAnyPersonByEmail(){
        System.out.print("Enter Email: ");
        String email= StudentService.InputUtil.input.next();
        boolean foundStudent=StudentService.searchStudentByEmail(email);
        boolean foundTeacher=TeacherService.searchTeacherByEmail(email);
        if (!foundStudent && !foundTeacher) {
            System.out.println("Person Not Found");
        }
    }
    public static void searchAnyPersonById(){
        System.out.print("Enter ID: ");
        int personId = StudentService.InputUtil.input.nextInt();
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
        System.out.print("Enter ID: ");
        int personId = StudentService.InputUtil.input.nextInt();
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
