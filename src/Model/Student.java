package Model;

public class Student {
    private int studentId;
    String studentName;
    int age;
    String email;
    static int studentCount;
    static int count=0;


  public Student(String studentName, int age, String email)
    {
        this.studentName = studentName;
        this.age = age;
        this.email = email;
        this.studentId = ++count;
    }

    @Override
    public String toString() {
      return "Roll No:"+ studentId + "\nStudent Name: "  + studentName + "\nStudent Age:" + age + "\nStudent Email:" + email;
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
        this.studentName = studentName;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setEmail(String email) {
        this.email = email;
    }


}
