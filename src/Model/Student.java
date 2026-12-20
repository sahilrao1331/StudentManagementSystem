package Model;
import Enums.StudentStatus;

public class Student extends Person {

    private final int studentId;
    private StudentStatus status;
    private static int studentCount;
    private static int count = 0;
    private String course;
    private Address address;

    public Student(String studentName, int age, String course) {
        this(studentName, age, "",course);
    }

    public Student(String name, int age, String email,String course) {
        super(name,validateAge(age),email);
        this.studentId = ++count;
        setCourse(course);
        setStatus(StudentStatus.Active);
        incrementStudentCount();
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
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

    private static int validateAge(int age) {
     if(age < 18 || age > 25)
         throw new IllegalArgumentException("Invalid Age");
     else
         return age;
    }

    @Override
    public String toString() {
        return "Roll No:" + this.getStudentId()
                + "\nName: " + getName()
                + "\nAge:" + getAge()
                + "\nEmail:" + getEmail()
                + "\nCourse" + getCourse()
                + "\nStatus:" + getStatus();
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

    public void updateDetails(String name, int age, String email, String course, StudentStatus status) {
        validateAge(age);
        validatePersonalDetails(name, age, email);
        setName(name);
        setAge(age);
        setEmail(email);
        setCourse(course);
        setStatus(status);
    }

    public void setAddress(Address address) {
        this.address = address;
    }
}
