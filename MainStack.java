package Stack;

import java.util.Scanner;


public class MainStack {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Stack1 st = new Stack1<>(6);
         while (true) {
                         System.out.print("""
                            1 - Push Function 
                            2 - Pop Function 
                            3 - Peek Function 
                            4 - Display Function
                            5 - Delete item from Stack
                            6 - Display by recursive
                            7 - reverse Function
                            8 - Exit From Programming
                            Enter Choose Operation : """);
                        int chooseOperation = in.nextInt();
                        switch (chooseOperation) {
                            case 1: 
                             st.push(7);
                             st.push("Rami");
                             st.push('M');
                             st.push(5);
                             st.push('@');
                             st.push(2);
                             break;
                             case 2 :
                             st.pop();
                             break;
                             case 3 :
                             System.err.println("peek = "+st.peek());
                             break;
                             case 4 :
                             st.display();
                             break;
                             case 5 :
                             st.deleteItem('M');
                             break;
                             case 6:
                             st.display(st.top);
                             break;
                             case 7:
                             st.reverse(st.top);
                             break;
                             case 8 :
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
    
    //  switch(Choice_Display Choice){
    //  case Choice.DISPLAY:
        
        
    // }
}
