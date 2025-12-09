package Arrays1;
import java.util.Arrays;
import java.util.Objects;
import java.util.Queue;
import java.util.Scanner;

public class Arrays1<T> {
    
    T data1[];
    int cur;
    @SuppressWarnings("unchecked")
    public Arrays1(){
        data1 = (T[]) new Object[10];
        cur = -1;
    }
    public Arrays1(int size){
        data1 =(T[]) new Object[size];
        cur = -1;
    }
    public boolean isEmpty(){return cur == -1;}
    public boolean isFull(){return cur == data1.length - 1;}
    public void insert1(T item){
        if (isFull()) {
            System.out.println("Array is full");
            return;
        }
        data1[++cur] = item;
        System.out.println("Added Successfully");
    }
    public void display1(){
        System.out.println("The element is : ");
        for (int i = 0; i <= cur; i++) {
            System.out.print(data1[i]+"\t");
        }
        System.out.println();
    }

    public void deleteItem1(T item){
        if (isEmpty()) {
            System.out.println("Array is empty");
            return;
        }
        boolean found = true;
        for (int i = 0; i <= cur; i++) {
            if (data1[i].equals(item)) {
                for (int j = i; j < cur; j++) {
                    data1[j] = data1[j+1];
                }
                found = false;
                data1[cur] = null;
                cur--;
                break;
            }
        }
        if (found) {
                System.out.println("Element is not found");
        }
    }
      public void delWithRepFirst(T item){
            int count = 0;
            for (int i = 0; i < data1.length; i++) {
                if (data1[i].equals(item)) {
                    count++;
                    if (count != 1) {
                        data1[i] = null;
                    }
                }
            }
            if (count == 0) {
                System.out.println("Not found");
            }
            System.out.println("The elements after remove are : ");
            System.out.println(Arrays.toString(data1));
        }  



     T data2[][];
     T Queue[];
     int row,col , length;
    @SuppressWarnings("unchecked")
        public Arrays1(int row , int col){
            data2 = (T[][]) new Object[row][col];
            Queue = (T[]) new Object[row*col];
            this.row = row;
            this.col = col;
            length = 0;
        }
        public boolean isEmpty2(){return length == 0;}
        public boolean isFull2(){return (row*col) == length;}
        public void insert2(T item){
            if (isFull2()) {
                System.out.println("Array is full");
                return;
            }
            for (int i = 0; i < row; i++) {
                for (int j = 0; j < col; j++) {
                    if(data2[i][j] == null){
                        data2[i][j] = item;
                        return;
                    }
                }
            }
            length++;
        }
        public void display2(){
            if (isEmpty2()) {
                System.out.println("Array is empty");
                return;
            }
            System.out.println("\nThe element  : ");
            System.out.println(Arrays.deepToString(data2));
        }

        public void deleteItem2(T item){
             int rows = data2.length;
           System.err.println("rows = "+rows);
           int cols = data2[0].length;
           System.out.println("cols = "+cols);
           boolean found = false;

           for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (data2[r][c] == item) {
                    found = true;
                for (int j = c; j < cols - 1; j++) {
                    data2[r][j] = data2[r][j+1];
                }
                for (int i = r+1; i < rows ; i++) {
                    data2[i-1][cols-1] = data2[i][0]; 
                    for (int j = 0; j < cols -1 ; j++) {
                        data2[i][j] = data2[i][j+1];
                    }
                }
                data2[rows - 1][cols -1 ]=null;
                break;
                }
            }
            if (found) {
                break;
            }
        }
        System.out.println("\nThe element after remove are : ");
        System.out.println(Arrays.deepToString(data2));
        }


        public T[] toLinearQueue(){
        //   T[] Queue = (T[]) new Object[row*col];

          int index = 0;
          for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                Queue[index++] = data2[i][j];
            }
          }
          System.out.println("Array Queue is : "+Arrays.toString(Queue));
          return Queue;
        }
        public T[] removeDuplicates(T[] Queue , T item){
            if (isEmpty2()) {
                System.out.println("Array is empty");
                return Queue;
            }
            boolean found = false;
            int n = Queue.length;
            for (int i = 0; i < n; i++) {
                if (Queue[i] != null && Objects.equals(Queue[i], item)) {
                    found = true;
                    for (int j = i; j < n - 1; j++) {
                       Queue[j] = Queue[j+1];
                        }
                        Queue[n-1] = null;
                        i--;
                        }
                    }
                    if (!found) {
                        System.out.println("The item is not found");
                }
                System.out.println("Array Queue is : "+Arrays.toString(Queue));
                return Queue; 
        }

        public void toTwoD(T[] Queue){
            // T[][] arr = (T[][]) new Object[row][col];
            int index = 0;
            for (int i = 0; i < row; i++) {
                for (int j = 0; j < col; j++) {
                    data2[i][j] = Queue[index++];
                }
            }
            System.out.println("Array Two Dimasional is : "+Arrays.deepToString(data2));
        }

        public void Method(T item){
            toLinearQueue();
            removeDuplicates(Queue, item);
            toTwoD(Queue);
        }
    
}
