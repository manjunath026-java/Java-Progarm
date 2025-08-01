package java8Features.FunctionalInterface;

import java.util.function.BiConsumer;

public class Program1 {
    public static void main(String[] args) {
        BiConsumer<String,String> bi=(a,b)-> System.out.println(a+b);
        bi.accept("manju","musturu");
        System.out.println(bi);
        Predicate<String> pre=s->s.length()>5;
        System.out.println(pre.test("man"));
    }
}
