package java8Features.Stream;

import java.util.Arrays;
import java.util.stream.Stream;

public class StreamDistinct {
    public static void main(String[] args) {
        Integer[] arr={1,5,2,7,4,4,2,0,9};
        Stream<Integer> str= Arrays.stream(arr).distinct();
        Stream<Integer> str1= Arrays.stream(arr).sorted();
        
Stream<Integer> str2=Arrays.stream(arr).sorted((Integer val1,Integer val2)-> val2-val1);
        System.out.println(str2.toList());
    }
}
