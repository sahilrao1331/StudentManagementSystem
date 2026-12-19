package Service;

public class PersonDirectoryService {

    public static void viewAllPersons(){
        StudentService.viewAllStudents();
        System.out.println();
        TeacherService.viewAllTeachers();
    }
    public static void searchAnyPersonByName(){
        System.out.print("Enter Name: ");
        String name= StudentService.InputUtil.input.next();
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
        int id = StudentService.InputUtil.input.nextInt();
        boolean foundStudent = StudentService.searchStudentById(id);
        boolean foundTeacher = TeacherService.searchTeacherById(id);
        if (!foundStudent && !foundTeacher) {
            System.out.println("Person Not Found");
        }
    }
    public static void identifyPerson(){
        System.out.print("Enter ID: ");
        int id = StudentService.InputUtil.input.nextInt();
        int foundStudent = StudentService.searchIfStudentExistsWithPersonID(id);
        int foundTeacher = TeacherService.searchIfTeacherExistsWithPersonID(id);
        if(foundStudent == -1 && foundTeacher == -1){
            System.out.println("Person Not Found");
        }
        if(foundStudent != -1){
            System.out.println("Person Is Student");
            StudentService.searchStudentById(foundStudent);
            return;
        }
        if(foundTeacher != -1){
            System.out.println("Person Is Teacher");
            TeacherService.searchTeacherById(foundTeacher);
            return;
        }

    }
}
