package java8Features.Stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamFlatMap {
    public static void main(String[] args) {
List<List<String>> sentences= Arrays.asList(
        Arrays.asList("hello","how","are","you"),
        Arrays.asList("i","am","fine","thank","you"),
        Arrays.asList("what", "is", "your", "name")
        
);
Stream<List<String>> sentance=sentences.stream()
        .flatMap((List<String> s)->sentences.stream());
        System.out.println(sentance.toList());


    }

}
