
import java.util.Scanner;

import ArrayList.MainArrayList;
import LinkedList.MainLinkedList;
import Queue1.MainQueue;
import Stack.MainStack;
import Arrays1.MainArrays;
import DoublyLinkedList.DoublyMain;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        // MainArrays main =new MainArrays();
        System.out.println("---------> Welcome to you in my project");
        while (true) {
            System.out.print("""
                     1 - Array(ONE AND Two-DEMATIONAL ARRAY)
                     2 -Array List
                     3 - linked List
                     4 - Stack
                     5 -  Queue
                     6 - Doubly LinkedList
                    Choose Number :""");
            int chooseNum = in.nextInt();
            switch (chooseNum) {
                case 1:
                    MainArrays.main(null);
                    break;
                case 2:
                    MainArrayList.main(args);
                    break;
                case 3:
                    MainLinkedList.main(args);
                    break;
                case 4:
                    MainStack.main(null);
                    break;
                case 5:
                    MainQueue.main(args);
                    break;
                case 6:
                    DoublyMain.main(args);
                    break;
                case 7:
                    System.exit(6);
                    break;
                default:
                    System.out.println("wrong choice");
                    break;
            }
        }

        // Array1D arr1 = new Array1D(5);
        // arr1.insert();
        // arr1.display();
        // arr1.deleteItem(70);
        // arr1.display();

        // Array2D arr2 = new Array2D(2,3);
        // arr2.insert();
        // arr2.display();
        // arr2.deleteItem(40);
        // arr2.display();

        // ArrayList1 arr = new ArrayList1();
        // arr.insert(10);
        // arr.insert(20);
        // arr.insert(30);
        // arr.insert(30);
        // arr.insert(40);
        // arr.insert(50);
        // arr.insert(60);

        // System.out.println(arr.getNextItem(40));
        // System.out.println(arr.length());
        // // arr.makeEmpty();
        // arr.deleteItem(30);
        // arr.print();
        // System.out.println(arr.CurrentPosition);
        // System.out.println("length = "+arr.length());

        // Stack1 st = new Stack1();
        // st.push(0);
        // st.push(1);
        // st.push(2);
        // st.push(3);
        // st.push(4);
        // st.push(5);
        // st.push(6);
        // st.push(7);
        // st.push(8);
        // st.push(9);
        // // st.push(10);

        // // st.pop();
        // // st.pop();
        // // st.pop();
        // // st.pop();
        // // st.pop();
        // // st.pop();
        // // st.pop();
        // // // st.pop();
        // // // st.pop();

        // // // System.out.println("Peek = "+st.peek());
        // // st.pop();
        // st.display();
    }
}