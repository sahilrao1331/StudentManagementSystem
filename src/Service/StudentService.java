package Service;

import Model.Student;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentService {
  private static ArrayList<Student> students = new ArrayList<>();
   static Scanner sc = new Scanner(System.in);
public static void registerStudent(){
    System.out.println("Enter your student name:");
    String name= sc.nextLine();
    System.out.println("Enter your student age:");
    int age= sc.nextInt();
    System.out.println("Enter your student email:");
    String email= sc.next();
    students.add(new Student(name,age,email));
    System.out.println("Student with details -> name:" +name +", age:" + age + ", email:"+ email + " has been registered successfully!");

}
public static void viewAllStudent(){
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
            s.setStudentName(name);
            System.out.println("Enter Student Age:");
            int age= sc.nextInt();
            s.setAge(age);
            System.out.println("Enter Student Email:");
            String email= sc.next();
            s.setEmail(email);
            System.out.println("Enter Student Email:");
            String email1= sc.next();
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

}
