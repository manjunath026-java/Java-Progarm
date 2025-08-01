package java8Features.MethodRef;

import java.util.function.BiFunction;

public class program1 {
    public static int add(int a,int b){;

        return a+b;
    }

    public static void main(String[] args) {
        BiFunction<Integer,Integer,Integer> meth=(a,b)-> program1.add(a,b);
        System.out.println(meth.apply(3,5));
        BiFunction<Integer,Integer,Integer> meth1=program1::add;
        System.out.println("method refe"+meth.apply(+9,6));
    }
}
