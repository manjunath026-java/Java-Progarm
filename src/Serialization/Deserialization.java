package Serialization;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Deserialization {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        FileInputStream f=new FileInputStream("C:\\Users\\user\\Downloads\\demouserDetails\\TreesPratice\\src\\Serialization\\test1.txt");
        ObjectInputStream obj=new ObjectInputStream(f);
        Emp e=(Emp) obj.readObject();
      System.out.println(e.EmpName);
      System.out.println(e.id);
      System.out.println(e.salary);
      System.out.println(e.depName);
      System.out.println(e.password);

    }
}
