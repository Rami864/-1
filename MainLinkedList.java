package LinkedList;

import java.util.Scanner;

public class MainLinkedList {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        LinkedList1 link = new LinkedList1<>();
        while (true) {
                        System.out.print("""
                                1 - Add First for Linked List 
                                2 - Add Last for Linked List
                                3 - Add After item for Linked List
                                4 - Insert At Position for Linked List (Home Work)
                                5 - Display items from Array List
                                6 - Count Nodes by recursive (Home work)
                                7 - Exit from programming
                                choose operation :  """);
                        int chooseOperation = in.nextInt();
                        switch (chooseOperation) {
                            case 1 :
                            link.addFirst(link.new Node('@'));
                            link.addFirst(link.new Node('R'));
                            link.addFirst(link.new Node("Rami"));
                            link.addFirst(link.new Node(1));
                            link.addFirst(link.new Node(2.14));
                            break;
                            case 2 :
                            link.addLast(link.new Node('m'));
                            break;
                            case 3 :
                            link.addAfter(link.new Node(5), 'm');
                            break;
                            case 4 :
                            link.insertAtPos(link.new Node('&'),2);
                            link.insertAtPos(link.new Node('*'),3);
                            break;
                            case 5 : 
                            link.display();
                            break;
                            case 6 :
                            System.out.println("Count Nodes = "+link.countNodes(link.head));
                            break; 
                            case 7 :
                            System.out.println("Exit Successfully from programming");
                            break;
                             default:
                        System.out.println("wrong choice");
                        break;
                        }
                        if (chooseOperation == 7) {
                            break;
                        }
                    }
    }
}
