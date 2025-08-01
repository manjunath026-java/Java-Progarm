package java8Features.MethodRef;

import java.util.Arrays;
import java.util.List;

public class InstanceMethodArbit {
    public static void main(String[] args) {
        List<String> list= Arrays.asList("manju","hello","is","there");
//        list.forEach(name-> System.out.println(name.toUpperCase()));


        list.forEach(System.out::println);
    }
}
