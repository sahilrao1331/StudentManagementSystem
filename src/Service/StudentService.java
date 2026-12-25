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
    return InputUtil.readLine("Enter your student name:");
}
public static int getStudentAgeInputs(){
    return InputUtil.readInt("Enter your student age:");
}
public static String getStudentEmailInputs(){
    return InputUtil.readLine("Enter your student email:");
}
public static String getStudentCourseInputs(){
    return InputUtil.readLine("Enter your student course:");
}
public static StudentStatus getStudentStatusInputs(){
    return InputUtil.readEnum("Enter Student Status:", StudentStatus.class);
}
public static int getStudentIDInputs(){
    return InputUtil.readInt("Enter Student ID:");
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
    int rollNo= InputUtil.readInt("Enter Student Roll No:");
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
    int rollNo= InputUtil.readInt("Enter Student Roll No:");
    for(Student s:students){
        if(s.getStudentId()==rollNo){
            System.out.println("Enter Student Address:");
            String city = InputUtil.readLine("Enter City Name:");
            int pincode = InputUtil.readInt("Enter City Pincode:");
            String landmark = InputUtil.readLine("Enter Landmarks:");
            ArrayList<String> landmarks = new ArrayList<>(Arrays.asList(landmark.split("\\s+")));
            s.setAddress(new Address(city,pincode,landmarks));
            System.out.println("Student Address Added successfully!");
            return;
        }
    }
    System.out.println("Student Not Found");
}

public static class InputUtil{
    private static final Scanner input = new Scanner(System.in);

    public static String readLine(String prompt) {
        System.out.println(prompt);
        return input.nextLine().trim();
    }

    public static int readInt(String prompt) {
        while (true) {
            System.out.println(prompt);
            String value = input.nextLine().trim();
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    public static <E extends Enum<E>> E readEnum(String prompt, Class<E> enumType) {
        while (true) {
            System.out.println(prompt);
            String value = input.nextLine().trim();
            for (E option : enumType.getEnumConstants()) {
                if (option.name().equalsIgnoreCase(value)) {
                    return option;
                }
            }
            System.out.println("Invalid value. Enter one of: "
                    + String.join(", ", Arrays.stream(enumType.getEnumConstants())
                    .map(Enum::name)
                    .toArray(String[]::new)));
        }
    }

}

}
