package ArrayList;
import java.util.Scanner;

public class MainArrayList {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList1 arrList = new ArrayList1<>(7);
      while (true) {
                        System.out.print("""
                                1 - insert to Array List
                                2 - Delete item from Array List 
                                3 - Get Next Item from Array List 
                                4 - Make Empty Array List
                                5 - Find out Length Array List
                                6 - Display items from Array List
                                7 - Exit from programming
                                choose operation :  """);
                        int chooseOperation = in.nextInt();
                        switch (chooseOperation) {
                            case 1:
                            System.out.print("Enter id : ");
                            int num = in.nextInt();
                              arrList.insert(num);
                              in.nextLine();
                            System.out.print("Enter Student : ");
                            String name = in.nextLine();
                            arrList.insert(name);
                            System.out.print("Enter sex(M(Male) or F(Famle)) : ");
                            char sex = in.nextLine().toUpperCase().charAt(0);
                            arrList.insert(sex);    
                            System.out.println("Added successfully");
                            break;
                            case 2 :
                            System.out.print("Enter id for delete it : ");
                            int id = in.nextInt();
                              arrList.deleteItem(id);
                               break;
                               case 3 :
                                System.out.println(arrList.getNextItem(1));
                                 break;
                                 case 4 : 
                                 arrList.makeEmpty();
                                 break;
                                 case 5 :
                                  System.out.println(arrList.length());
                                 break;
                                 case 6 :
                                 arrList.display();
                                 break;
                                 case 7 :
                                  System.out.println("Exit Successfully from programming");
                                  break;
                            default:
                                System.out.println("Wrong Choice");
                                break;
                        }
                       if (chooseOperation == 7) {
                        break;
                       }
                    }  

    }
}
