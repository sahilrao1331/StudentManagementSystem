package Service;

import Enums.TeacherStatus;
import Model.Teacher;

import java.util.ArrayList;

public class TeacherService {
    private static final ArrayList<Teacher> teachers = new ArrayList<>();

    public static String getTeacherNameInput() {
        System.out.println("Enter teacher name:");
        return StudentService.InputUtil.input.next();
    }

    public static int getTeacherAgeInput() {
        System.out.println("Enter teacher age:");
        return StudentService.InputUtil.input.nextInt();
    }

    public static String getTeacherEmailInput() {
        System.out.println("Enter teacher email:");
        return StudentService.InputUtil.input.next();
    }

    public static int getTeacherIdInput() {
        System.out.println("Enter teacher ID:");
        return StudentService.InputUtil.input.nextInt();
    }

    public static TeacherStatus getTeacherStatusInput() {
        System.out.println("Enter employment status (Active/Inactive):");
        return TeacherStatus.valueOf(StudentService.InputUtil.input.next());
    }

    public static void registerTeacher() {
        try {
            Teacher teacher = new Teacher(
                    getTeacherNameInput(),
                    getTeacherAgeInput(),
                    getTeacherEmailInput());
            teachers.add(teacher);
            System.out.println("Teacher registered successfully!");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void viewAllTeachers() {
        if (teachers.isEmpty()) {
            System.out.println("There are currently zero teachers.");
            return;
        }
        for (Teacher teacher : teachers) {
            System.out.println(teacher);
            System.out.println();
        }
    }

    public static void searchTeacherById() {
        Teacher teacher = findTeacherById(getTeacherIdInput());
        if (teacher == null) {
            System.out.println("Teacher Not Found");
            return;
        }
        System.out.println(teacher);
    }

    public static void viewTeacherProfile() {
        Teacher teacher = findTeacherById(getTeacherIdInput());
        if (teacher == null) {
            System.out.println("Teacher Not Found");
            return;
        }
        System.out.println("Complete Teacher Profile:");
        System.out.println(teacher);
    }

    public static void updateTeacher() {
        Teacher teacher = findTeacherById(getTeacherIdInput());
        if (teacher == null) {
            System.out.println("Teacher Not Found");
            return;
        }

        try {
            teacher.setName(getTeacherNameInput());
            teacher.setAge(getTeacherAgeInput());
            teacher.setEmail(getTeacherEmailInput());
            teacher.setStatus(getTeacherStatusInput());
            System.out.println("Teacher updated successfully!");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void deleteTeacher() {
        Teacher teacher = findTeacherById(getTeacherIdInput());
        if (teacher == null) {
            System.out.println("Teacher Not Found");
            return;
        }
        teachers.remove(teacher);
        Teacher.decrementTeacherCount();
        System.out.println("Teacher deleted successfully!");
    }

    public static void viewTeachersByStatus() {
        System.out.println("Active Teachers:");
        printTeachersByStatus(TeacherStatus.Active);
        System.out.println("Inactive Teachers:");
        printTeachersByStatus(TeacherStatus.Inactive);
    }

    public static void searchTeachersByName() {
        String name = getTeacherNameInput();
        boolean found = false;
        for (Teacher teacher : teachers) {
            if (teacher.getName().equals(name)) {
                System.out.println(teacher);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Teacher Not Found");
        }
    }

    private static Teacher findTeacherById(int teacherId) {
        for (Teacher teacher : teachers) {
            if (teacher.getTeacherId() == teacherId) {
                return teacher;
            }
        }
        return null;
    }

    private static void printTeachersByStatus(TeacherStatus status) {
        boolean found = false;
        for (Teacher teacher : teachers) {
            if (teacher.getStatus() == status) {
                System.out.println(teacher);
                System.out.println();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No " + status + " teachers.");
        }
    }
}
