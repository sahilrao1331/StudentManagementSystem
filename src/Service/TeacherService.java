package Service;

import Enums.TeacherStatus;
import Model.Teacher;

import java.util.ArrayList;

import static Model.Person.decrementPersonCount;

public class TeacherService {
    private static final ArrayList<Teacher> teachers = new ArrayList<>();

    public static String getTeacherNameInput() {
        System.out.println("Enter teacher name:");
        StudentService.InputUtil.input.nextLine();
        return StudentService.InputUtil.input.nextLine();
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
        if (!searchTeacherById(getTeacherIdInput())) {
            System.out.println("Teacher Not Found");
        }
    }

    public static boolean searchTeacherById(int teacherId) {
        Teacher teacher = findTeacherById(teacherId);
        if (teacher == null) {
            return false;
        }
        System.out.println(teacher);
        return true;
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
            String name = getTeacherNameInput();
            int age = getTeacherAgeInput();
            String email = getTeacherEmailInput();
            TeacherStatus status = getTeacherStatusInput();
            teacher.updateDetails(name, age, email, status);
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
        decrementPersonCount();
        System.out.println("Teacher deleted successfully!");
    }

    public static void viewTeachersByStatus() {
        System.out.println("Active Teachers:");
        printTeachersByStatus(TeacherStatus.Active);
        System.out.println("Inactive Teachers:");
        printTeachersByStatus(TeacherStatus.Inactive);
    }

    public static void searchTeacherByName() {
        String name = getTeacherNameInput();
        if (!searchTeacherByName(name)) {
            System.out.println("Teacher Not Found");
        }
    }

    public static boolean searchTeacherByName(String name) {
        boolean found = false;
        for (Teacher teacher : teachers) {
            if (teacher.getName().equals(name)) {
                System.out.println(teacher);
                found = true;
            }
        }
        return found;
    }

    public static void searchTeacherByEmail() {
        String email = getTeacherEmailInput();
        if (!searchTeacherByEmail(email)) {
            System.out.println("Teacher Not Found");
        }
    }

    public static boolean searchTeacherByEmail(String email) {
        boolean found = false;
        for (Teacher teacher : teachers) {
            if (teacher.getEmail().equals(email)) {
                System.out.println(teacher);
                found = true;
            }
        }
        return found;
    }

    public static int searchIfTeacherExistsWithPersonID(int personId) {
        for (Teacher teacher : teachers) {
            if (teacher.getPersonId() == personId) {
                return teacher.getTeacherId();
            }
        }
        return -1;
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
