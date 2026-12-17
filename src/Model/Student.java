
package Model;

public class Student {

    private final int studentId;
    private String studentName;
    private int age;
    private String email;

    private static int studentCount;
    private static int count = 0;

    public Student() {
        throw new IllegalArgumentException("Invalid Details");
    }

    public Student(String studentName) {
        throw new IllegalArgumentException("Please enter student age");
    }

    public Student(String studentName, int age) {
        this(studentName, age, "");
    }

    public Student(String studentName, int age, String email) {

        if (validateName(studentName)) {
            this.studentName = studentName;
        } else {
            throw new IllegalArgumentException("Invalid Student Name");
        }

        if (validateAge(age)) {
            this.age = age;
        } else {
            throw new IllegalArgumentException("Invalid Age");
        }

        if (email == null || email.isEmpty() || validateEmail(email)) {
            this.email = email;
        } else {
            throw new IllegalArgumentException("Invalid Email");
        }

        this.studentId = ++count;
        incrementStudentCount();
    }

    public static void decrementStudentCount() {
        studentCount--;
    }
    public static void incrementStudentCount() {
        studentCount++;
    }

    private boolean validateAge(int age) {
        return age >= 18 && age <= 25;
    }

    private boolean validateName(String name) {
        return name != null && name.length() >= 5;
    }

    private boolean validateEmail(String email) {
        return email.contains("@")
                && email.contains(".com")
                && email.indexOf("@") < email.indexOf(".com");
    }

    @Override
    public String toString() {
        return "Roll No:" + this.getStudentId()
                + "\nStudent Name: " + studentName
                + "\nStudent Age:" + age
                + "\nStudent Email:" + email;
    }

    public String getStudentName() {
        return studentName;
    }

    public int getAge() {
        return age;
    }

    public String getEmail() {
        return email;
    }

    public static int getStudentCount() {
        return studentCount;
    }

    public static int getCount() {
        return count;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentName(String studentName) {
        if (validateName(studentName)) {
            this.studentName = studentName;
        } else {
            throw new IllegalArgumentException("Invalid Student Name");
        }
    }

    public void setAge(int age) {
        if (validateAge(age)) {
            this.age = age;
        } else {
            throw new IllegalArgumentException("Invalid Age");
        }
    }

    public void setEmail(String email) {
        if (email == null || email.isEmpty() || validateEmail(email)) {
            this.email = email;
        } else {
            throw new IllegalArgumentException("Invalid Email");
        }
    }
}
