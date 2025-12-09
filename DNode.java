package DoublyLinkedList;

import java.util.Objects;

public class DNode {
    private Student studentData;
    private DNode prev;
    private DNode next;

    public DNode() {
        this.next = this.prev = null;
    }

    public DNode(Student studentData) {
        this();
        this.studentData = studentData;
    }

    public Student getStudentData() {
        return studentData;
    }

    public void setStudentData(Student studentData) {
        this.studentData = studentData;
    }

    public DNode getPrev() {
        return prev;
    }

    public void setPrev(DNode prev) {
        this.prev = prev;
    }

    public DNode getNext() {
        return next;
    }

    public void setNext(DNode next) {
        this.next = next;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("DNode{");
        sb.append("StudetnData = ").append(studentData);
        sb.append("}");
        return sb.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final DNode other = (DNode) obj;
        return Objects.equals(this.studentData, other.studentData);
    }
}