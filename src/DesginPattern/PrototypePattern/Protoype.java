package DesginPattern.PrototypePattern;

public class Protoype {
    public static void main(String[] args) {
        Student obj=new Student(20,55,"manju");
        Student clonobj=(Student) obj.clone();
        System.out.println(clonobj.name);
        System.out.println(clonobj.age);



    }
}
