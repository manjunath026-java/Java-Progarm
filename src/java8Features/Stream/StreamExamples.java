package java8Features.Stream;

import java.util.ArrayList;
import java.util.List;

public class StreamExamples {
    public static void main(String[] args) {
        List<Integer> list=new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
      long output=list.stream().filter((Integer sal)-> sal>=2).count();
        System.out.println(output);
    }
}
