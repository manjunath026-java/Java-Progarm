package Serialization;

import java.io.Serializable;

public class Emp implements Serializable {
    public static  String depName="SOFTWARE";
    int id;
    String EmpName;
    double salary;
   transient public String password;

    public Emp(int id,String empName,double salary,String password) {

        this.EmpName=empName;
        this.id=id;
        this.salary=salary;
        this.password=password;
    }
}
