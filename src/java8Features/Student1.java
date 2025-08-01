package java8Features;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Student1 {
    int id;
    String name;
    Student1(int id, String name){
        this.id=id;
        this.name=name;

    }
    @Override
    public String toString(){
        return id+" "+name;
    }

    public static void main(String[] args) {
        List<Student1> list=new ArrayList<>();
        list.add(new Student1(1,"manju"));
        list.add(new Student1(2,"bro"));
        list.add(new Student1(3,"arc"));
        list.add(new Student1(4,"jagan"));
        Collections.sort(list, new Comparator<Student1>() {
            @Override
            public int compare(Student1 s1, Student1 s2) {
                return s1.name.compareTo(s2.name);
            }
        });
        for(Student1 s: list){
            System.out.println(s);
        }

    }
}
