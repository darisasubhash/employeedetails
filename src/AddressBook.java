import java.util.ArrayList;
import java.util.Scanner;

public class AddressBook {
   public static ArrayList<Contact> contactlist = new ArrayList<Contact>();

    public void addNewContact() {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter firstname");
        String firstname = scan.next();
        System.out.println("Enter LastName");
        String lastname = scan.next();
        System.out.println("Enter address");
        String address = scan.next();
        System.out.println("Enter city");
        String city = scan.next();
        System.out.println("Enter state");
        String state = scan.next();
        System.out.println("Enter zip");
        int zip = scan.nextInt();
        System.out.println("Enter phonenumber");
        int phonenumber = scan.nextInt();
        System.out.println("Enter email");
        String email = scan.next();
        Contact a = new Contact(firstname, lastname, address, city, state, zip, phonenumber, email);
        contactlist.add(a);
        System.out.println("Added Successfully");
    }

    public void editDetails(ArrayList<Contact> contactlist) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the firstame");
        String firstname = sc.next();
        for (Contact contact : contactlist) {

            if (contact.getFirstname().equalsIgnoreCase(firstname)) {
                System.out.println("Enter your First Name");
                firstname = sc.next();
                System.out.println("Enter your  Last Name");
                String lastname = sc.next();
                System.out.println("Enter your  Address");
                String address = sc.next();
                System.out.println("Enter your City");
                String city = sc.next();
                System.out.println("Enter your State");
                String state = sc.next();
                System.out.println("Enter your Zip");
                int zip = sc.nextInt();
                System.out.println("Enter your Phone Number");
                int phoneNumber = sc.nextInt();
                System.out.println("Enter your email");
                String email = sc.next();
            } else  {
                System.out.println("Please enter the correct Contact name ");
            }
        }

    }
    public void addingMultipleDetails(){
        Scanner scan=new Scanner (System.in);
        System.out.println("Enter the number of user you want to enter");
        int n=scan.nextInt();
        for(int i=0;i<n;i++){
            System.out.println("Enter firstname");
            String firstname = scan.next();
            System.out.println("Enter LastName");
            String lastname = scan.next();
            System.out.println("Enter address");
            String address = scan.next();
            System.out.println("Enter city");
            String city = scan.next();
            System.out.println("Enter state");
            String state = scan.next();
            System.out.println("Enter zip");
            int zip = scan.nextInt();
            System.out.println("Enter phonenumber");
            int phonenumber = scan.nextInt();
            System.out.println("Enter email");
            String email = scan.next();
            Contact a = new Contact(firstname, lastname, address, city, state, zip, phonenumber, email);
            contactlist.add(a);
            System.out.println("Added Successfully");

        }
    }
}