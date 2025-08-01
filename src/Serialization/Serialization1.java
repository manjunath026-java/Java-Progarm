package Serialization;

import java8Features.MethodRef.Employee;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class Serialization1 {
    public static void main(String[] args) throws IOException {
        Emp emp=new Emp(13,"manju",230000.0,"Manju123");
        emp.depName="JavaDeve";
        Emp emp1=new Emp(15,"sai",240000.0,"sai1223");
        emp.depName="JavaDeve";

        FileOutputStream file=new FileOutputStream("C:\\Users\\user\\Downloads\\demouserDetails\\TreesPratice\\src\\Serialization\\test1.txt");
        ObjectOutputStream ste=new ObjectOutputStream(file);
        ste.writeObject(emp);
 ste.close();
 file.close();


    }
}



