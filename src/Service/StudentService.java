package Service;
import java.util.Scanner;
import Model.Student;

import java.util.ArrayList;

public class StudentService {
  private static ArrayList<Student> students = new ArrayList<>();

  public static void studentDashboard(){
      System.out.println();
      System.out.println("============================================================================");
      System.out.println("                       Student Management Dashboard                         ");
      System.out.println("============================================================================");

      while(true){
          System.out.println("Select an option:");
          System.out.println("1. Register Student");
          System.out.println("2. View All Students");
          System.out.println("3. Search Student");
          System.out.println("4. Update Student");
          System.out.println("5. Delete Student");
          System.out.println("6. Exit");
          System.out.print("Enter your choice: ");
          int choice= InputUtil.input.nextInt();
          switch (choice)
          {
              case 1:
                  registerStudent();
                  break;
              case 2:
                  viewAllStudent();
                  break;
              case 3:
                  searchStudent();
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

public static void registerStudent(){
    System.out.println("Enter your student name:");
    String name= InputUtil.input.next();
    System.out.println("Enter your student age:");
    int age= InputUtil.input.nextInt();
    System.out.println("Enter your student email:");
    String email= InputUtil.input.next();
    try{
        Student student = new Student(name,age,email);
        students.add(student);
        System.out.println("Student with details -> name:" +name +", age:" + age + ", email:"+ email + " has been registered successfully!");
    }
    catch(IllegalArgumentException e){
        System.out.println(e.getMessage());
    }

}
public static void viewAllStudent(){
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
    System.out.println("Enter Student Roll No:");
    int rollNo= InputUtil.input.nextInt();
    for(Student s:students){
        if(s.getStudentId()==rollNo){
            System.out.println("Enter Student Name:");
            String name= InputUtil.input.next();
            try {
                s.setStudentName(name);
            }
            catch(IllegalArgumentException e){
                System.out.println(e.getMessage());
                return;
            }
            System.out.println("Enter Student Age:");
            int age= InputUtil.input.nextInt();
            try {
                s.setAge(age);
            }
            catch(IllegalArgumentException e){
                System.out.println(e.getMessage());
                return;
            }
            System.out.println("Enter Student Email:");
            String email= InputUtil.input.next();
            try {
                s.setEmail(email);
            }
            catch(IllegalArgumentException e){
                System.out.println(e.getMessage());
                return;
            }
            System.out.println("Student with details -> name:" +name +", age:" + age + ", email:"+ email + " has been Updated successfully!");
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
            System.out.println("Student deleted successfully!");
            return;
        }
    }
    System.out.println("Student Not Found");
}
public static void searchStudent(){
    System.out.println("Enter Student Roll No:");
    int rollNo= InputUtil.input.nextInt();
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
