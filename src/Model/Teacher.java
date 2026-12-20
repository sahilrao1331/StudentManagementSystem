package Model;

import Enums.TeacherStatus;

public class Teacher extends Person {

    private final int teacherId;
    private TeacherStatus status;

    private static int teacherCount;
    private static int count;

    public Teacher(String name, int age, String email) {
        super(name, age, email);
        this.teacherId = ++count;
        this.status = TeacherStatus.Active;
        teacherCount++;
    }

    public int getTeacherId() {
        return teacherId;
    }

    public TeacherStatus getStatus() {
        return status;
    }

    public void setStatus(TeacherStatus status) {
        this.status = status;
    }

    public void updateDetails(String name, int age, String email, TeacherStatus status) {
        validatePersonalDetails(name, age, email);
        setName(name);
        setAge(age);
        setEmail(email);
        setStatus(status);
    }

    public static int getTeacherCount() {
        return teacherCount;
    }

    public static void decrementTeacherCount() {
        teacherCount--;
    }

    @Override
    public String toString() {
        return "Teacher ID: " + teacherId
                + "\nName: " + getName()
                + "\nAge: " + getAge()
                + "\nEmail: " + getEmail()
                + "\nEmployment Status: " + status;
    }
}
