package DoublyLinkedList;

import java.util.Objects;
import java.util.Scanner;


public class Student {
    private String name;
    private long ID;
    private Departments dept;
    private Levels level;

    public Student() {
        this.ID = System.currentTimeMillis();
        try {
            
        } catch (Exception e) {
            
        }
    }

    public Student(String name, Departments dept, Levels level) {
        this();
        this.name = name;
        this.dept = dept;
        this.level = level;
    }

    public long getID() {
        return ID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Departments getDept() {
        return dept;
    }

    public void setDept(Departments dept) {
        this.dept = dept;
    }

    public Levels getLevel() {
        return level;
    }

    public void setLevel(Levels level) {
        this.level = level;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        sb.append("name = ").append(name);
        sb.append("     ID = ").append(ID);
        sb.append("      dept = ").append(dept);
        sb.append("    level = ").append(level);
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
        final Student other = (Student) obj;
        if (this.ID != other.ID) {
            return false;
        }
        if (!Objects.equals(this.name, other.name)) {
            return false;
        }
        if (this.dept != other.dept) {
            return false;
        }
        return this.level == other.level;
    }

}