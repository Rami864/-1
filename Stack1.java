package Stack;
enum Choice_Display{
  DISPLAY,
  RECURSIVE_DISPLAY,
  reverse
}
public class Stack1<T> {
      T []data;
    int top;
    public Stack1(int size){
        data =(T[])new Object[size];
        top = -1;
    }
    public Stack1(){
        data =(T[])new Object[10];
        top = -1;
    }
    public boolean isEmpty(){return top == -1;}
    public boolean isFull(){return top == data.length - 1;}

    public void push(T item){
        if (isFull()) {
            System.out.println("Stack is full");
            return;
        }
        data[++top] = item;
        System.out.println("Addation successfully");
    }
    public T pop(){
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return null;
        }
         return data[top--];
    }
    public T peek(){
        if (isEmpty()) {
            System.out.println("Stack is empty"); 
            return null;
        }
        return data[top];
    }
    public void display(){
        if (isEmpty()) {
            System.out.println("stack underflow");
            return;
        }
        for (int i = top; i >= 0; i--) {
         System.out.println("["+data[i]+"]");
        }
    }
    public void display(int n){
        if (n ==-1) {
            return;
        }
        System.out.println(data[n]);
       display(n-1);
    }
    public void reverse(int n){
        if (n == -1) {
            return;
        }
        reverse(n-1);
        System.out.println(data[n]);
    }
   
     void deleteItem(T item){
        if(isEmpty()){
            System.out.println("stack underflow");
            return;
        }
        Stack1<T> sc=new Stack1<>((top+1));
        while(!isEmpty()){
            if(peek()==item){
                System.out.println("Element "+pop()+" was deleted successfull");
                break;
            }else{
                sc.push(pop());
            }
        }
        //move elements from new stack sc to the main stack
        while(!sc.isEmpty()){
            push(sc.pop());
        }   
    }


    // class Node{
    //     int data;
    //     Node next;
    //     public Node(int data){
    //         this.data = data;
    //         this.next = null;
    //     }
    // }
    // Node top;
    // public Stack1(){
    //     top = null;
    // }
    // boolean isEmpty(){
    //     return top == null;
    // }

    // public void push(int element){
    //     Node newNode = new Node(element);
    //     newNode.next = top;
    //     top = newNode;
    // }

    // public void display(){
    //     if (isEmpty()) {
    //         System.out.println("is empty");
    //     }else{
    //         Node cur = top;
    //         while (cur != null) {
    //             System.out.println(cur.data);
    //             cur = cur.next;
    //         }
    //     }
    // }
  
}

