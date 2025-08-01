package java8Features.Stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamPeek {
    public static void main(String[] args) {
        List<Integer> num= Arrays.asList(2,1,3,4,6);
        Stream<Integer> numStr=num.stream()
                .filter((Integer val)->val>2)
                .peek((Integer val)-> System.out.println(val))
                .map((Integer val)->val*1);
        List<Integer> numList=numStr.collect(Collectors.toList());
        System.out.println(numList);
    }
}
