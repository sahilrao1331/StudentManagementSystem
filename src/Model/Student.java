package Model;
import Enums.StudentStatus;
import java.util.ArrayList;
import java.util.List;

public class Student extends Person {

    private final int studentId;
    private ArrayList<String> Courses;
    private StudentStatus status;



    private static int studentCount;
    private static int count = 0;

    public Student(String studentName, int age) {
        this(studentName, age, "");
    }

    public Student(String name, int age, String email) {
        super(name,email);
        setAge(validateAge(age));
        this.studentId = ++count;
        this.Courses = new ArrayList<>(List.of("Hindi","English","Math","Physics","Chemistry"));
        status=StudentStatus.Active;
        incrementStudentCount();
    }

    public ArrayList<String> getCourses() {
        return Courses;
    }

    public void addCourses(String course) {
        Courses.add(course);
    }

    public StudentStatus getStatus() {
        return status;
    }

    public void setStatus(StudentStatus status) {
        this.status = status;
    }

    public static void decrementStudentCount() {
        studentCount--;
    }
    public static void incrementStudentCount() {
        studentCount++;
    }

    private int validateAge(int age) {
     if(age < 18 || age > 25)
         throw new IllegalArgumentException("Invalid Age");
     else
         return age;
    }

    @Override
    public String toString() {
        return "Roll No:" + this.getStudentId()
                + "\nStudent Name: " + getName()
                + "\nStudent Age:" + getAge()
                + "\nStudent Email:" + getEmail();
    }

    public static int getStudentCount() {
        return studentCount;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setAge(int age) {
       super.setAge(validateAge(age));
    }
}
