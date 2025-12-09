package Queue1;

import java.util.Scanner;

public class MainQueue {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Queue qu = new Queue<>();
        CQueue cq = new CQueue<>();
        System.out.print("Enter your choice\n(1 - Queue \n 2 - Circular Queue) : ");
        int choice = in.nextInt();
        if (choice == 1) {
            while (true) {
                System.out.print("""
                        1 - Enqueue function
                        2 - Dequeue function
                        3 - Get Front function
                        4 - Get rear function
                        5 - Delete Item function
                        6 - Display function
                        7 - Exit from programming
                         Enter Choose Operation :
                        """);
                int chooseOperation = in.nextInt();
                switch (chooseOperation) {
                    case 1:
                        qu.Enqueue(1);
                        qu.Enqueue("Rami");
                        qu.Enqueue('M');
                        qu.Enqueue(3.14);
                        qu.Enqueue('@');
                        qu.Enqueue(6);
                        break;
                    case 2:
                        qu.Dequeue();
                        break;
                    case 3:
                        System.out.println("Front = " + qu.getFront());
                        break;
                    case 4:
                        System.out.println("Rear = " + qu.getrear());
                        break;
                    case 5:
                        qu.deleteItem(4);
                        qu.deleteItem('M');
                        break;
                    case 6:
                        qu.display();
                        break;
                    case 7:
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
        } else {
            while (true) {
                System.out.print("""
                        1 - Enqueue function
                        2 - Dequeue function
                        3 - Get Front function
                        4 - Get rear function
                        5 - Delete Item function
                        6 - Display function
                        7 - Print length
                        8 - Exit from programming
                        Enter Choose Operation :
                        """);
                int chooseOperation = in.nextInt();
                switch (chooseOperation) {
                    case 1:
                        cq.Enqueue(1);
                        cq.Enqueue("Yemen");
                        cq.Enqueue(3.16);
                        cq.Enqueue('@');
                        cq.Enqueue('*');
                        cq.Enqueue(6);
                        cq.Enqueue('#');
                        cq.Enqueue(8);
                        cq.Enqueue(9);

                        // cq.Enqueue(6);
                        break;
                    case 2:
                        cq.Dequeue();
                        break;
                    case 3:
                        System.out.println(cq.getFront());
                        break;
                    case 4:
                        System.out.println(cq.getrear());
                        break;
                    case 5:
                        System.out.println("Enter item : ");
                        int n = in.nextInt();
                        cq.remove(n);
                        break;
                    case 6:
                        cq.display();
                        break;
                    case 7:
                        System.out.println("Length = " + cq.length);
                        break;
                    case 8:
                        System.out.println("Exit Successfully from programming");
                        break;
                    default:
                        System.out.println("wrong choice");
                        break;
                }
                if (chooseOperation == 8) {
                    break;
                }

            }
        }
    }
}
