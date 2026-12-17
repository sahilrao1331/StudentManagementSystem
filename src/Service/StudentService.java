package Service;
import java.util.Scanner;
import Model.Student;

import java.util.ArrayList;

public class StudentService {
  private static ArrayList<Student> students = new ArrayList<>();
   static Scanner sc = new Scanner(System.in);
public static void registerStudent(){
    System.out.println("Enter your student name:");
    String name= sc.next();
    System.out.println("Enter your student age:");
    int age= sc.nextInt();
    System.out.println("Enter your student email:");
    String email= sc.next();
    try{
        Student student = new Student(name,age,email);
        students.add(student);
        System.out.println("Student with details -> name:" +name +", age:" + age + ", email:"+ email + " has been registered successfully!");
    }
    catch(Exception e){
        System.out.println(e.getMessage());
    }

}
public static void viewAllStudent(){
    if(Student.getStudentCount()==0)
    {
        System.out.println("There is currently zero student");
    }
    System.out.println("All Student Details:");
for(Student s:students){
    System.out.println(s.toString());
    System.out.println();
}
}

public static void updateStudent(){
    System.out.println("Enter Student Roll No:");
    int rollNo= sc.nextInt();
    for(Student s:students){
        if(s.getStudentId()==rollNo){
            System.out.println("Enter Student Name:");
            String name= sc.next();
            try {
                s.setStudentName(name);
            }
            catch(Exception e){
                System.out.println(e.getMessage());
            }
            System.out.println("Enter Student Age:");
            int age= sc.nextInt();
            try {
                s.setAge(age);
            }
            catch(Exception e){
                System.out.println(e.getMessage());
            }
            System.out.println("Enter Student Email:");
            String email= sc.next();
            try {
                s.setEmail(email);
            }
            catch(Exception e){
                System.out.println(e.getMessage());
            }
            System.out.println("Student with details -> name:" +name +", age:" + age + ", email:"+ email + " has been Updated successfully!");
            return;
        }
    }
    System.out.println("Student Not Found");

}
public static void deleteStudent(){
    System.out.println("Enter Student Roll No:");
    int rollNo= sc.nextInt();
    for(Student s:students){
        if(s.getStudentId()==rollNo){
            students.remove(s);
            System.out.println("Student deleted successfully!");
            return;
        }
    }
    System.out.println("Student Not Found");
}
public static void searchStudent(){
    System.out.println("Enter Student Roll No:");
    int rollNo= sc.nextInt();
    for(Student s:students){
        if(s.getStudentId()==rollNo){
            System.out.println(s.toString());
            return;
        }
    }
    System.out.println("Student Not Found");

}

public static class InputUtil{
    public final static Scanner input = new Scanner(System.in);
}


}
