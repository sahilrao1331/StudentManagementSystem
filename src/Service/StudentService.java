package Service;
import java.util.Arrays;
import java.util.Scanner;

import Enums.StudentStatus;
import Model.Address;
import Model.Student;

import java.util.ArrayList;

import static Model.Person.decrementPersonCount;

public class StudentService {
  private final static ArrayList<Student> students = new ArrayList<>();

public static String getStudentNameInputs(){
    System.out.println("Enter your student name:");
    InputUtil.input.nextLine();
    return InputUtil.input.nextLine();
}
public static int getStudentAgeInputs(){
    System.out.println("Enter your student age:");
    return InputUtil.input.nextInt();
}
public static String getStudentEmailInputs(){
    System.out.println("Enter your student email:");
    return InputUtil.input.next();
}
public static String getStudentCourseInputs(){
    System.out.println("Enter your student course:");
    return InputUtil.input.next();
}
public static StudentStatus getStudentStatusInputs(){
    System.out.println("Enter Student Status:");
    String status= InputUtil.input.next();
    return StudentStatus.valueOf(status);
}
public static int getStudentIDInputs(){
    System.out.println("Enter Student ID:");
    return InputUtil.input.nextInt();
}

public static void registerStudent(){
    try{
        Student student = new Student(getStudentNameInputs(),getStudentAgeInputs(),getStudentEmailInputs(),getStudentCourseInputs());
        students.add(student);
        System.out.println("Student with details -> name:" +student.getName() +", age:" + student.getAge() + ", email:"+ student.getEmail() + ", Course:"+ student.getCourse() +" has been registered successfully!");
    }
    catch(IllegalArgumentException e){
        System.out.println(e.getMessage());
    }

}
public static void viewAllStudents(){
    if(Student.getStudentCount()==0)
    {
        System.out.println("There is currently zero student");
        return;
    }
    System.out.println("All Student Details:");
    for(Student s:students){
        System.out.println(s.toString());
        System.out.println();
    }
}

public static void updateStudent(){
    int rollNo= getStudentIDInputs();
    for (int i = 0; i < students.size(); i++) {
        Student s = students.get(i);
        if (s.getStudentId() == rollNo) {
            try {
                String name = getStudentNameInputs();
                int age = getStudentAgeInputs();
                String email = getStudentEmailInputs();
                String course = getStudentCourseInputs();
                StudentStatus status = getStudentStatusInputs();
                s.updateDetails(name, age, email, course, status);
                System.out.println("Student updated successfully!");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
            return;
        }
    }
    System.out.println("Student Not Found");

}
public static void deleteStudent(){
    System.out.println("Enter Student Roll No:");
    int rollNo= InputUtil.input.nextInt();
    for(Student s:students){
        if(s.getStudentId()==rollNo){
            students.remove(s);
            Student.decrementStudentCount();
            decrementPersonCount();
            System.out.println("Student deleted successfully!");
            return;
        }
    }
    System.out.println("Student Not Found");
}
public static void searchStudentByRollNo(){
    int rollNo= getStudentIDInputs();
    if (!searchStudentById(rollNo)) {
        System.out.println("Student Not Found");
    }
}

public static boolean searchStudentById(int studentId){
    for(Student s:students){
        if(s.getStudentId()==studentId){
            System.out.println(s);
            return true;
        }
    }
    return false;
}


public static void searchStudentByName(){
    String name= getStudentNameInputs();
    if(!searchStudentByName(name))
        {
        System.out.println("Student Not Found");
        }
}

public static boolean searchStudentByName(String name){
    boolean flag = false;
    for(Student s:students){
        if(s.getName().equals(name)){
            System.out.println(s);
            flag=true;
        }
    }
    return flag;
}

public static void studentByStatus()
{
    StudentStatus status= getStudentStatusInputs();
    boolean found = false;
    for(Student s:students){
        if (s.getStatus() == status){
            System.out.println(s);
            found = true;
        }
    }
    if (!found) {
        System.out.println("No students found with status: " + status);
    }
}

public static void searchStudentByEmail(){
    String email= getStudentEmailInputs();
    if(!searchStudentByEmail(email)){
        System.out.println("Student Not Found");
    }
}
public static boolean searchStudentByEmail(String email){
    boolean flag=false;
    for(Student s:students){
        if(s.getEmail().equals(email)){
            System.out.println(s);
            flag=true;
        }
    }
    return flag;
}

public static int searchIfStudentExistsWithPersonID(int personId){
    for(Student s:students){
        if(s.getPersonId()==personId){
            return s.getStudentId();
        }
    }
    return -1;
}

public static void addStudentAddress(){
    System.out.println("Enter Student Roll No:");
    int rollNo= InputUtil.input.nextInt();
    for(Student s:students){
        if(s.getStudentId()==rollNo){
            System.out.println("Enter Student Address:");
            System.out.println("Enter City Name:");
            InputUtil.input.nextLine();
            String city = InputUtil.input.nextLine();
            System.out.println("Enter City Pincode:");
            int pincode = InputUtil.input.nextInt();
            System.out.println("Enter Landmarks:");
            InputUtil.input.nextLine();
            String landmark = InputUtil.input.nextLine();
            ArrayList<String> landmarks = new ArrayList<>(Arrays.asList(landmark.split(" ")));
            s.setAddress(new Address(city,pincode,landmarks));
            System.out.println("Student Address Added successfully!");
            return;
        }
    }
    System.out.println("Student Not Found");
}

public static class InputUtil{
    public final static Scanner input = new Scanner(System.in);
}

}
