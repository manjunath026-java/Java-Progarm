package java8Features.Stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamLimit {
    public static void main(String[] args) {
        List<Integer> num= Arrays.asList(2,1,3,4,6);
//        Stream<Integer> numstr=num.stream().sorted()
//                .limit(3);
        Stream<Integer> numstr=num.stream().skip(3);
        List<Integer> numList=numstr.toList();
        System.out.println(numList);
//        num.stream().filter((a,b)-> a+b);
    }
}
