package LinkedList;
public class LinkedList1<T> {
    public class Node<T> {
        T data;
        Node next;

        public Node(T data) {
            this.data = data;
            next = null;
        }
        public Node(){}
    }

    Node head;
    int length;

    public LinkedList1() {
        head = null;
        length = 0;
    }

    boolean isEmpty() {
        return head == null;
    }

    public void addFirst(Node n) {
        n.next = head;
        head = n;
        length++;
    }

    public void addLast(Node n) {
        if (isEmpty()) {
            head = n;
            length++;
            return;
        }
        Node Current = head;
        while (Current.next != null) {
            Current = Current.next;
        }
        Current.next = n;
        System.out.println("addition success");
        length++;
    }

    Node find(T data) {
        if (isEmpty()) {
            System.out.println("List is empty");
            return null;
        }
        Node cur = head;
        System.out.println("head = "+head);
        for (cur = head; cur != null; cur = cur.next) {
            if (cur.data == data) {
                break;
            }
        }
        return cur;
    }

    public void addAfter(Node n, T data) {
        if (isEmpty()) {
            System.out.println("List is empty");
            return;
        }
        Node result = find(data);
        while (result != null) {
            n.next = result.next;
            result.next = n;
            length++;
            System.out.println("addition was success");
            return;
        }
        System.out.println("element is not found");
    }

    public void display() {
        Node cur = head;
        while (cur != null) {
            System.out.print(cur.data + " ");
            cur = cur.next;
        }
        System.out.println();
    }
    public void insertAtPos(Node n, int pos) {
        // Node result = find(pos);
        if (pos < 0 || pos > length) {
            System.out.println("Out of Range");
            return;
        }
        if (pos == 0) {
            addFirst(n);
        }else if (pos == length) {
            addLast(n);
        }else{
            Node cur = head;
            for (int i = 1; i < pos; i++) {
                cur = cur.next;
            }
            n.next = cur.next;
            cur.next = n;
            length++;
            System.out.println("addition was success");
        }
    }
    public int countNodes(Node n){
        if (n != null ) {
            return 1 + countNodes(n.next);
        }
        return 0;
    }
}
