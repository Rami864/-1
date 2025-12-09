package Queue1;

public class Queue<T> {
       private int front;
       private int rear;
       private T []data;
       public Queue(){
        data = (T[]) new Object[10];
        front = rear = -1;
       }
       public Queue(int size){
        data = (T[]) new Object[size];
        front = rear = -1;
       }
       boolean isFull(){return rear == data.length -1 ;}
       boolean isEmpty(){return front == rear;}
       public void Enqueue(T item){
        if (isFull()) {
            System.out.println("Queue is full");
            return;
        }
        data[++rear] = item;
       }
       T Dequeue(){
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return null;
        }
        return data[++front];
       }
       T getFront(){
        if (isEmpty()) {
            return null;
        }
        return data[front+1];
       }
       T getrear(){
        if (isEmpty()) {
            return null;
        }
        return data[rear];
       }
       public void display(){
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }
        for (int i = front+1; i <= rear; i++) {
            System.out.print("["+data[i]+"]");
        }
        System.out.println();
       }
       public void deleteItem(T item){
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }
        for (int i = front+1; i <= rear; i++) {
            if (data[i].equals(item)) {
                for (int j =i; j < rear; j++) {
                    data[j] = data[j+1];
                }
                rear--;
                break;
            }
        }
       }
  }

        
