package java8Features.FunctionalInterface;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CompareToSort {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(7, 3, 8, 1, 5);

Optional<Integer> min=numbers.stream().min((a, b)->a.compareTo(b));
        System.out.println("minmum"+min);
Optional<Integer> max=numbers.stream().max((a,b)->a.compareTo(b));
        System.out.println(max);
        List<Integer> ascending=numbers.stream()
                .sorted((a,b)->a.compareTo(b))
                .toList();
        System.out.println("Ascending order"+ascending);
        List<Integer> desc=numbers.stream().sorted((a,b)->b.compareTo(a)).collect(Collectors.toList());
        System.out.println(desc);
//        // Ascending order using compareTo
//        List<Integer> ascending = numbers.stream()
//                .sorted((a, b) -> a.compareTo(b))
//                .collect(Collectors.toList());
//
//        System.out.println("Ascending (compareTo): " + ascending);

        // Descending order using compareTo
        List<Integer> descending = numbers.stream()
                .sorted((a, b) -> b.compareTo(a))
                .collect(Collectors.toList());

        System.out.println("Descending (compareTo): " + descending);

        Stream.of(1,11,111,22,2222,2222,2222).forEach(x-> System.out.println(x));
        String[] nums={"Code","manju","erfg"};
        Stream.of(nums).filter(x->x.length()>4).forEach(x-> System.out.println(x));


    }
}
