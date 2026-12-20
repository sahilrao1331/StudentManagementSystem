package Model;

abstract public class Person {
    private int personId;
    private String name;
    private int age;
    private String email;
    private static int count=0;
    private static int personCount=0;

    Person(String name,int age, String email) {
        setName(name);
        setAge(age);
        setEmail(email);
        incrementPersonCount();
        personId=++count;
    }

    public static void incrementPersonCount()
    {
        ++personCount;
    }
    public static void  decrementPersonCount()
    {
        --personCount;
    }

    public int getPersonId() {
        return personId;
    }

    public void setPersonId(int personId) {
        this.personId = personId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = validateName(name);
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = validateAge(age);
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email =validateEmail(email);
    }

    protected void validatePersonalDetails(String name, int age, String email) {
        validateName(name);
        validateAge(age);
        validateEmail(email);
    }

    private int validateAge(int age) {
        if (age < 0 || age > 100) {
            throw new IllegalArgumentException("Invalid Age Format");
        }
        return age;
    }
    private String validateName(String name) {
        if(name == null || name.length() < 5 || !name.matches("[a-zA-Z ]+")) {
            throw new IllegalArgumentException("Invalid Name Format");
        }
        return name;
    }

    private String validateEmail(String email) {
        if (email == null || email.isBlank()) {
            return "";
        }
        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            throw new IllegalArgumentException("Invalid Email");
        }
        return email;
    }

}
