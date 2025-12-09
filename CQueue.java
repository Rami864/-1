package Queue1;

public class CQueue<T> {
    T []data;
    int front , rear;
    int length = 0;
    public CQueue(){
        data = (T[]) new Object[10];
        front = rear = 0;
    }
    public CQueue(int size){
        data = (T[]) new Object[size];
        front = rear = 0;
    }
    boolean isEmpty(){return length == 0;}
    boolean isFull(){return (rear+1)%data.length == front;}
    
    public void Enqueue(T item){
        if (isFull()) {
            System.out.println("Queue is full");
            return;
        }
        rear = (rear + 1)%data.length;
        data[rear] = item;
        length++;
    }
    T Dequeue(){
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return null;
        }
        front = (front + 1)%data.length;
        length--;
        return data[front];
    }
    T getFront(){
        if (isEmpty()) {
            return null;
        }
        return data[(front+1)%data.length]; 
    }
    T getrear(){
        if (isEmpty()) {
            return null;
        }
        return data[rear];
    }
    void display(){
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }
        for(int i = front+1 ; i !=rear; i=(i+1)%data.length){
            System.out.print("["+data[i]+"]");
        }
        System.out.print("["+data[rear]+"]");

        System.out.println();
    }
    public void remove(T item){
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return ;
        }
        int i,j,next;
        boolean found = false;
        i = (front+1)%data.length;
        while (i != (rear+1)%data.length) {
            if (data[i] == item) {
                found =true;
                break;
            }
            i =(i+1)%data.length;
        }
            // length--;
        if (!found) {
            System.out.println("Item not found");
            return;
        }
        j = i;
        while (j != rear) {
            next = (j+1)%data.length;
            data[j] = data[next];
             j= next;
        }
        rear = (rear - 1 +data.length)%data.length;
        System.out.println("Delete Successfully");
            length--;

    }
}
