import java.util.Scanner;
import java.util.ArrayList;

class Contact{
    public String name = null;
    public String number = null;

    public Contact(String name, String number)
    {
        this.name = name;
        this.number = number;
    }

    public void displayC()
    {
        System.out.println("name : " + this.name + " ,number : " + this.number);
    }
}

public class Phone{
    ArrayList<Contact> contacts = new ArrayList<Contact>();

    private void addContact(Contact contact)
    {
        contacts.add(contact);
    }

    private void delContact(String name)
    {
        int i = 0;
        while (i< contacts.size() && name.equals(contacts.get(i).name))
        {
            i++;
        }
        if (i< contacts.size()) contacts.remove(i);
    }

    private void display()
    {
        for (Contact contact : contacts)
        {
            contact.displayC();
        }
    }

    public static void main(String[] args)
    {
        Phone phone = new Phone();
        Scanner scanner = new Scanner(System.in);

        System.out.println("---------------Phone---------------");
        System.out.println("1 : Add contact.");
        System.out.println("2 : remove contact.");
        System.out.println("3 : Display.");
        System.out.println("0 : Quit.");

        System.out.print("Your choice : ");

        int choice = scanner.nextInt();

        while (choice != 0)
        {
            switch (choice)
            {
                case (1) :
                    System.out.print("name : ");
                    String name = scanner.next();
                    System.out.print("number : ");
                    String number = scanner.next();
                    Contact contact = new Contact(name, number);
                    phone.addContact(contact);
                    break;
                
                case (2) : 
                    System.out.print("name : ");
                    String name2 = scanner.next();
                    phone.delContact(name2);
                    break;
                
                case (3) :
                    phone.display();
                    break;
                
                default :
                    System.out.println("please chose a valid number");
            }
            System.out.print("Your choice : ");

            choice = scanner.nextInt();
        }

        System.out.println("byee!");
        
        
    }
}