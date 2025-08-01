package java8Features.FunctionalInterface;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class StreamProgram {
    public static void main(String[] args) {
        List<Integer> list=new ArrayList<>();
        list.add(12);
        list.add(19);
        list.add(44);
        Stream<Integer> str=list.stream().map(i->i*i);
       // long streamCount= str.sorted() .count();
//        str.forEach(x-> System.out.println(x));
//        System.out.println(streamCount);
      // Stream<Integer> newfilter=
        Object[] obj=str.toArray();
        for(Object o:obj){
            System.out.println(o);
        }
     //   System.out.println(obj);
    }
}
