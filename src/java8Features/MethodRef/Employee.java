package java8Features.MethodRef;

import java8Features.FunctionalInterface.Function;
import java8Features.FunctionalInterface.Supplier;

public class Employee {
    public Employee(){
        System.out.println("Employee created");
    }
    public  Employee(String name){
        System.out.println("emplyee       "+name+"      created");
    }

    public static void main(String[] args) {
        Supplier<Employee> emp1=()->new Employee();
        emp1.get();

        Supplier<Employee> emp2=Employee::new;
        emp2.get();
        Function<String,Employee> emp3=Employee::new;
        emp3.apply("manjunath");
    }
}
