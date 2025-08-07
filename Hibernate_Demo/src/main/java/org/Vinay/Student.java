package org.Vinay;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Student_Updated") //Here we are changing the table name from Student to Student_Updated by using @Table(class="Student_Updated")
public class Student {

    @Id
    @Column(name="id_updated") // Here this line is used to change the column name from id to id_updated.
    private int id;
    @Column(name="name_updated") // Here this line is used to change the column name from name to name_updated.
    private String name;
    private int marks;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", marks=" + marks +
                '}';
    }
}
