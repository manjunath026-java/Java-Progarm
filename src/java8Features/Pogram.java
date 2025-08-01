package java8Features;

import java.util.Collections;
import java.util.function.BiFunction;
import java.util.stream.Collectors;

public class   Pogram {
        public static void main(String[] args) {
//            BiFunction<String, String, String> concat = (s1, s2) -> s1 + " " + s2;
//            System.out.println(concat.apply("Hello", "World"));  // Output: Hello World
            String str="HelloWorld";
            String coll=str.chars()
                    .filter(ch-> "aeiousAEIOUS".contains(String.valueOf((char)ch)))
                    .mapToObj(ch->String.valueOf((char) ch))
                    .collect(Collectors.joining());
            System.out.println(coll);

        }
    }


