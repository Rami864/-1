package DoublyLinkedList;

import java.util.Scanner;

enum Departments {
    SE,
    IT,
    IMSE,
    RE,
    AIDS,
    COM,
    MRE,
    CNC;

    public static Departments choose(Scanner in) {
        System.out.println("Choose Department : ");
        Departments[] depts = values();
        for (int i = 0; i < depts.length; i++) {
            System.out.println(i + ": " + depts[i]);
        }
        int choice = in.nextInt();
        if (choice >= 0 && choice < depts.length) {
            return depts[choice];
        } else {
            System.out.println("Wrong choice! Returning IT as default");
            return IT;
        }
    }
}

enum Levels {
    LEVEL_ONE,
    LEVEL_TWO,
    LEVEL_THREE,
    LEVEL_FOUR,
    LEVEL_FIFE;

    public static Levels choose(Scanner in) {
        System.out.println("Choose Levels : ");
        Levels[] level = values();
        for (int i = 0; i < level.length; i++) {
            System.out.println(i + ": " + level[i]);
        }
        int choice = in.nextInt();
        if (choice >= 0 && choice < level.length) {
            return level[choice];
        } else {
            System.out.println("Wrong choice! Returning LEVEL_ONE as default");
            return LEVEL_ONE;
        }
    }

}

public class DoublyLinkedList {
    private DNode head, tail;
    int length ;

    public DoublyLinkedList() {
        this.head = this.tail = null;
        this.length = 0;
    }

    public boolean isEmpty() {
        return tail == null && head == null;
    }

    public void addFirst(DNode n) {
        if (isEmpty()) {
            this.head = this.tail = n;
        }else{
            n.setNext(head);
            head.setPrev(n);
            head = n;
        }
        length++;
    }

    public void addLast(DNode n) {
        if (isEmpty()) {
            this.head = this.tail = n;
        }else{
            tail.setNext(n);
            n.setPrev(tail);
            tail = n;
        }
        length++;
    }

    public DNode find(long id) {
        if (isEmpty()) {
            System.out.println("Doubly Linked List is empty");
            return null;
        }
        DNode cur = head;
        for (cur = head; cur != null; cur = cur.getNext()) {
            if (cur.getStudentData().getID() == id) {
                return cur;
            }
        }
        return null;
    }
    public void addAfter(DNode n , long afterID){
        if (isEmpty()) {
            System.out.println("Doubly Linked List is empty");
            return;
        }
        DNode cur = find(afterID);
        if (cur != null) {
         if (cur == tail) {
            addLast(n);
         }else{
            n.setNext(cur.getNext());
            n.setPrev(cur);
            cur.getNext().setPrev(n);
            cur.setNext(n);
            length++;
         }
         return;
        }
        System.out.println("The element is not found");
    }
    public void addBefore(DNode n , long id){
        if (isEmpty()) {
            System.out.println("Doubly Linked List is empty");
            return;
        }
        DNode cur = find(id);
        if (cur != null) {   
            if (cur == head) {
                addFirst(n);
            }else{
                cur.getPrev().setNext(n);
                n.setNext(cur);
                cur.setPrev(n);
                n.setPrev(cur.getPrev());
                length++;
            }
            return;
        }
        System.out.println("The element is not found");
    }
    public void deleteNode(long id){
        if (isEmpty()) {
            System.out.println("Doubly Linked List is empty");
            return;
        }
        DNode cur = find(id);
        if (cur == null) {
            System.out.println("The element is not found");
            return;
        }
        if (head == tail) {
            head = tail = null;
            length--;
        }else if (cur == head) {
            head = head.getNext();
            head.setPrev(null);
            length--;
        }else if (cur == tail) {
            tail = tail.getPrev();
            tail.setNext(null);
            length--;
        }else{
            cur.getPrev().setNext(cur.getNext());
            cur.getNext().setPrev(cur.getPrev());
            length--;
        }
        cur.setNext(null);
        cur.setPrev(null);
     }
     public void addAt(DNode n ,int pos){
        if (pos < 0 || pos > length) {
            System.out.println("Out Of Range");
        }else if (pos == 0) {
            addFirst(n);
        }else if (pos == length) {
            addLast(n);
        }else{
            DNode cur = head;
            for(int i = 1;i < pos ;i++){
                cur = cur.getNext();
            }
              n.setNext(cur.getNext());
            n.setPrev(cur);
            cur.getNext().setPrev(n);
            cur.setNext(n);
            length++;
        }
     }
     public void deleteAfter(long id){
        if (isEmpty()) {
            System.out.println("Doubly is empty");
            return;
        }
        DNode cur = find(id);
        if (cur == null || cur ==tail) {
            System.out.println("You can't do it");
        }else if (cur == tail.getPrev()) {
            tail = tail.getPrev();
            tail.setNext(null);
            length--;
        }else{
         cur.getNext().getNext().setPrev(cur);
         cur.setNext(cur.getNext().getNext());
         length--;
     }
     System.out.println("Deleted Successfully");
    }
    public void deleteBefore(long id){
        if (isEmpty()) {
         System.out.println("Doubly is empty");
            return;   
        }
        DNode cur = find(id);
        if (cur == null || cur == head) {
            System.out.println("You can't do it");
        }else if(cur == head.getNext()){
            head = head.getNext();
            head.setPrev(null);
            length--;
        }else{
            cur.getPrev().setNext(head);
            cur.getPrev().setNext(cur);
            length--;
        }
     System.out.println("Deleted Successfully");
    }
    public void deleteAt(int pos){
        if (pos < 0 || pos >= length) {
            System.out.println("Out of Range");
        }else if (pos == 0) {
            removeFirst();
        }else if (pos == length-1) {
            removeLast();
        }else{
            DNode cur = head;
            for(int i = 0 ; i < pos ;i++){
                cur = cur.getNext();
            } 
            cur.getPrev().setNext(cur.getNext());
            cur.getNext().setPrev(cur.getPrev());
            length--;
        }
        System.out.println("Deleted Succesfully");
    }
    public void removeFirst(){
        if (isEmpty()) {
            System.out.println("Doubly is empty");
        }else{
            head = head.getNext();
            head.setPrev(null);
            length--;
        }
    }
    public void removeLast(){
        if (isEmpty()) {
            System.out.println("Doubly is empty");
        }else{
            tail = tail.getPrev();
            tail.setNext(null);
            length--;
        }
    }
    public void display() {
        DNode cur = head;
        while (cur != null) {
            System.out.println(cur.getStudentData());
            cur = cur.getNext();
        }
    }

}
