package java8Features.Stream;

import java.util.List;
import java.util.Optional;

public class StreamReduce {
    public static void main(String[] args) {
        List<Integer> numbers=List.of(1,2,3,4,5,6,7,8,9,10);
        Optional<Integer> sum=numbers.stream().reduce((Integer val1,Integer val2)->val1*val2);
        System.out.println(sum.get());
    }
}
