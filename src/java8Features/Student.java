package java8Features;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Student implements  Comparable<Student> {
    int id;
    String name;
    Student (int id, String name){
        this.id=id;
        this.name=name;
    }


    @Override
    public String toString() {
        return id + " " + name;
    }

    public static void main(String[] args) {
        List<Student> list = new ArrayList<>();
        list.add(new Student(102, "Rahul"));
        list.add(new Student(101, "Amit"));
        list.add(new Student(103, "Priya"));

        Collections.sort(list);  // uses Comparable

        System.out.println("Sorted by ID using Comparable:");
        for (Student s : list)
            System.out.println(s);
    }

    @Override
    public int compareTo(Student s) {
        return this.id-s.id;
    }
}
