package ArrayList;
public class ArrayList1<T> {
    T data[];
    int CurrentPosition ;
    public ArrayList1(){
        data = (T[]) new Object[10];
        CurrentPosition = 0;
    }
    public ArrayList1(int size){
        data = (T[])new Object[size];
        CurrentPosition = 0;
    }
    public ArrayList1(T data[]){
        CurrentPosition = 0;
        this.data = data;
    }

    public boolean isFull(){return CurrentPosition == data.length -1 ;}
    public boolean isEmpty(){return CurrentPosition == -1; }

    public void insert(T item){
       if (isFull()) {
        System.out.println("Array List is full");
        return;
       }
       data[CurrentPosition++] = item;
    }

    public int search(T item){
        if (isEmpty()) {
            System.out.println("Array list is empty");
            return -1;
        }
        int index = 0;
        // boolean found = false;
        while (index <= CurrentPosition) {
            if (data[index] ==  item) {
                // found = true;
                return index;
                // break;
            }
                index++;
            }
            
            return -1;
        }

    public void deleteItem(T item){
        int indexFound = search(item);
        if (indexFound != -1) {
          for (int i =indexFound; i < data.length-1; i++) {
            data[i] = data[i+1];
          }
          CurrentPosition--;
          System.out.println("\t Item deleted successfully");
        }else{
            System.out.println("Not found");
        }
    }
     
    public T getNextItem(T item){
        int itemIsFound = search(item);
        // System.out.println(search(item));
        if (isEmpty()) {
            System.out.println("Array List is empty");
            return null;
        }
        if (itemIsFound != -1 && itemIsFound < CurrentPosition ) {
            return data[itemIsFound + 1];
        }else{
            // System.out.println("Item is not found");
            return null;
        }
    }
    void makeEmpty(){
        for (int i = 0; i < data.length; i++) {
            data[i] = null;
        }
    }
    int length(){
        return CurrentPosition - 1 ;
    }
    void display(){
        if (isEmpty()) {
            System.out.println("list is empty");
            return;
        }
        int index = 0; 
        System.out.print(" ");
        while (index != CurrentPosition) {
            System.out.print(data[index]+" ");
            index++;
        }
        System.out.println();
    }

    public void deleteItem1(T item){
        int indexFound = search(item);
        if (indexFound != -1) {
          for (int i =indexFound; i < data.length-1; i++) {
            data[i] = data[i+1];
          }
          CurrentPosition--;
          System.out.println("\t Item deleted successfully");
        }else{
            System.out.println("Not found");
        }
    }
     
}
