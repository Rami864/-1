package Arrays1;
import java.util.Queue;
import java.util.Scanner;

public class MainArrays<T> {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Arrays1 arr = new Arrays1<>(5);
        Arrays1 arr1 = new Arrays1<>(2, 3);

         Out:
        while (true) {
            System.out.print("""
                     1 - Array(ONE-DEMATIONAL ARRAY)
                     2 - Array(TWO-DEMATIONAL ARRAY)
                    Choose Number :""");
            int chooseNum = in.nextInt();
            switch (chooseNum) {
                case 1:
                    while (true) {

                        System.out.print("""           
                        1 - insert to ONEDEMATIONAL ARRAY
                        2 - Delete item from ONEDEMATIONAL ARRAY
                        3 - Display items from ONEDEMATIONAL ARRAY
                        4 - Exit from programming
                        choose operation :  """);
                        int chooseOperation = in.nextInt();
                        switch (chooseOperation) {
                            case 1:
                            arr.insert1("rami");
                            arr.insert1(1);
                            arr.insert1('M');
                            break;
                            case 2:
                                arr.deleteItem1('M');
                                break;
                            case 3:
                                arr.display1();
                                break;
                            case 4:
                                System.out.println("Exit successfully\n");
                                break;
                            case 5:
                                arr.delWithRepFirst(1);
                                break;
                            default:
                                System.out.println("wrong choice\n");
                                break;
                        }
                        if (chooseOperation == 4) {
                            break;
                        }
                    }
                
                    break Out;
                
                case 2:
                    while (true) {
                        System.out.print("""
                                1 - insert to ONEDEMATIONAL ARRAY
                                2 - Delete item from ONEDEMATIONAL ARRAY
                                3 - Display items from ONEDEMATIONAL ARRAY
                                4 - Exit from programming
                                choose operation :  """);
                        int chooseOperation = in.nextInt();
                        switch (chooseOperation) {
                            case 1:
                              arr1.insert2(1);
                            //   arr1.insert2("Mohammed");
                              arr1.insert2('M');
                              arr1.insert2('M');
                              arr1.insert2('M');
                                // arr1.insert2('R');
                              arr1.insert2('R');
                                arr1.insert2('M');
                                arr1.insert2('M');
                                arr1.insert2('M');
                                arr1.insert2('M');
                                arr1.insert2('M');
                              System.out.println("Len = "+arr1.length);
                                break;
                            case 2 :
                              arr1.deleteItem2('M');
                               break;
                               case 3 :
                                 arr1.display2();
                                 break;
                                 case 4 :
                                  System.out.println("Exit Successfully from programming");
                                  break;
                                  case 5:
                                  arr1.toLinearQueue();
                                  break;
                                  case 6:
                                    arr1.Method('M');
                                  break;
                            default:
                                System.out.println("Wrong Choice");
                                break;
                        }
                       if (chooseOperation == 4) {
                        break Out;
                       }
                    }
                    
            }
        }

    }
}
