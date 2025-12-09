package DoublyLinkedList;

import java.io.ObjectInputFilter.Status;
import java.util.Scanner;

public class DoublyMain {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        DoublyLinkedList list = new DoublyLinkedList();

        while (true) {
            System.out.print("""
                    1 - Add First for Doubly Linked List
                    2 - Add Last for Doubly Linked List
                    3 - Find Function
                    4 - Add After Node for Doubly Linked List
                    5 - Add Before Node for Doubly Linked List
                    6 - Delete Node for Doubly linked List
                    7 - Add At Position
                    8 - Delete After function
                    9 - Delete Before function
                    10 - Delete At position
                    11 - Display items from Doubly linked List
                    12 - Print Length
                    13 - Exit from programming
                    choose operation :  """);
            int chooseOperation = in.nextInt();
            switch (chooseOperation) {
                case 1:
                    System.out.print("Enter Student Name : ");
                    in.nextLine();
                    String name = in.nextLine();
                    Departments dept = Departments.choose(in);
                    Levels level = Levels.choose(in);
                    DNode n = new DNode(new Student(name, dept, level));
                    list.addFirst(n);
                    System.out.println("Added Successfully");
                    break;
                case 2:
                    System.out.print("Enter Student Name : ");
                    in.nextLine();
                    name = in.nextLine();
                    dept = Departments.choose(in);
                    level = Levels.choose(in);
                    n = new DNode(new Student(name, dept, level));
                    list.addLast(n);
                    System.out.println("Added Successfully");
                    break;
                    case 3:
                    System.out.print("Enter id : ");
                    long id = in.nextLong();
                    System.out.println(list.find(id));
                    break;
                    case 4:
                    System.out.print("Enter Student Name : ");
                    in.nextLine();
                    name = in.nextLine();
                    System.out.print("Enter id(addAfter) : ");
                    id = in.nextLong();
                    dept = Departments.choose(in);
                    level = Levels.choose(in);
                    n = new DNode(new Student(name, dept, level));
                    list.addAfter(n, id);
                    System.out.println("Added Successfully");
                    break;
                    case 5:
                    System.out.print("Enter Student Name : ");
                    in.nextLine();
                    name = in.nextLine();
                    System.out.print("Enter id(addBefore) : ");
                    id = in.nextLong();
                    dept = Departments.choose(in);
                    level = Levels.choose(in);
                    n = new DNode(new Student(name, dept, level));
                    list.addBefore(n, id);
                    System.out.println("Added Successfully");
                    break;
                    case 6:
                    System.out.print("Enter id for Node Which want delete : ");
                    id = in.nextLong();
                    list.deleteNode(id);
                    System.out.println("Deleted Successfully");
                    break;
                    case 7:
                    System.out.print("Enter pos : ");
                    int pos = in.nextInt();
                    System.out.print("Enter Student Name : ");
                    in.nextLine();
                    name = in.nextLine();
                    dept = Departments.choose(in);
                    level = Levels.choose(in);
                    n = new DNode(new Student(name, dept, level));
                    list.addAt(n, pos);
                    System.out.println("Added Successfully");
                    break;
                    case 8:
                    System.out.print("Enter id for Node Which want delete : ");
                    id = in.nextLong();
                    list.deleteAfter(id);
                    break;
                    case 9:
                    System.out.print("Enter id for Node Which want delete : ");
                    id = in.nextLong();
                    list.deleteBefore(id);
                    break;
                    case 10 :
                    System.out.print("Enter Position : ");
                    pos = in.nextInt();
                    list.deleteAt(pos);
                    break;
                    case 11:
                    list.display();
                    break;
                    case 12:
                    System.out.println("len = "+list.length);
                    break;
                    case 13:
                    System.out.println("Exit Successfully from programming");
                    break;
                    default:
                    System.out.println("wrong choice");
                    break;
            }
            if (chooseOperation == 13) {
                break;
            }
        }

    }
}
