import java.util.ArrayList;
import java.util.Scanner;

public class AddressBook {
    ArrayList<Contact> contactlist =new ArrayList<Contact>();
    Scanner scan=new Scanner(System.in);
    System.out.println("Enter FirstName");
    String firstname=scan.next();
    System.out.println("Enter LastName");
    String lastname=scan.next();
    System.out.println("Enter address");
    String address=scan.next();
    System.out.println("Enter city");
    String city=scan.next();
    System.out.println("Enter state");
    String state=scan.next();
    System.out.println("Enter zip");
    int zip=scan.nextInt();
    System.out.println("Enter phonenumber");
    int phonenumber=scan.nextInt();
    System.out.println("Enter email");
    String email=scan.next();
    Contact ct=new Contact(firstname,lastname, address,city, state,zip,phoneNumber,emial);
    contactlist.add(ct);
    System.out.println("Added Successfully");

}