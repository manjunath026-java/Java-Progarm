package java8Features.Stream;

import java.util.Map;
import java.util.stream.Stream;

public class StreamMap {
    public static void main(String[] args) {
        Stream<String> names=Stream.of("mANJU","HELLO","HOE","ARE","YOU");
        Stream<String> fil=names.map((String name)->name.toUpperCase());
        System.out.println(fil.toList());
    }
}
