import  java.util.Scanner;
import java.util.HashMap;
import java.util.Map;
public class ListOfAddressBooks {
    private Map<String, AddressBook> addressBooks = new HashMap<>();
    Scanner scan = new Scanner(System.in);
    public void addAddressBook() {
        System.out.println("Enter Address Book Name:");
        String name = scan.nextLine();
        if (addressBooks.containsKey(name)) {
            System.out.println("Address Book already exists");
            return;
        }
        addressBooks.put(name, new AddressBook());
        System.out.println("Address Book Added");
    }


}
