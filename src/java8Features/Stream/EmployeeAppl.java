package java8Features.Stream;

import java.util.Arrays;
import java.util.List;

public class EmployeeAppl {
    public static void main(String[] args) {
        List<Employee> list= Arrays.asList(
     new Employee(1,"manju"),
      new Employee(2,"SAI"),
                new Employee(3,"abi"),

        new Employee(4,"gai"),
        new Employee(5,"sath")

        );
        list.stream().map(m->"mr. "+m.getName()).forEach(System.out::println);



        list.stream()
                .filter(l->l.getId()>2)
                .forEach(System.out::println);

        list.stream().map(Employee::getName).forEach(System.out::println);

    }
}
