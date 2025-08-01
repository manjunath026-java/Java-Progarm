package java8Features.Stream;

import java.util.List;

public class StreamForEach {
    public static void main(String[] args) {
        List<Integer> num=List.of(2,1,4,7,10);
        num.stream().filter((Integer val)->val>=3)
                .toArray();
                //.forEach((Integer val)-> System.out.println(val));
        System.out.println(num);
    }
}
