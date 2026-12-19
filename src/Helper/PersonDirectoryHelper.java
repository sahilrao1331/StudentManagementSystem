package Helper;
import static Service.StudentService.*;
import static Service.PersonDirectoryService.*;
public class PersonDirectoryHelper {
    public static void personDirectory(){
        System.out.println();
        System.out.println("============================================================================");
        System.out.println("                       Person Directory Dashboard                           ");
        System.out.println("============================================================================");

        while(true){
            System.out.println("Select an option:");
            System.out.println("1. View All Persons");
            System.out.println("2. Search any person by name");
            System.out.println("3. Search any person by email");
            System.out.println("4. Find a person using their ID");
            System.out.println("5. Identify whether a person is a Student or Teacher");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice= InputUtil.input.nextInt();
            switch (choice)
            {
                case 1:
                    viewAllPersons();
                    break;
                case 2:
                    searchAnyPersonByName();
                    break;
                case 3:
                    searchAnyPersonByEmail();
                    break;
                case 4:
                    searchAnyPersonById();
                    break;
                case 5:
                    identifyPerson();
                    break;
                case 6:
                    System.out.println("Bye, thanks for visiting..!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice");
                    break;
            }
        }
    }
}
