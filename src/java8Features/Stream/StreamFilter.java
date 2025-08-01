package java8Features.Stream;

import java.util.List;
import java.util.stream.Stream;
// filyte the elements
public class StreamFilter {
    public static void main(String[] args) {
        Stream<String> names=Stream.of("Manju","hello","how","are","you");
        Stream<String> filteredNames=names.filter((String name)->name.length()>=3);
        List<String> filteredList=filteredNames.toList();
        System.out.println(filteredList);

    }
}
