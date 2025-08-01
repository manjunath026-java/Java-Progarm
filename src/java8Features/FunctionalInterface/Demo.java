package java8Features.FunctionalInterface;

public class Demo {
    public static int square(int x){
        return x*x;
    }

    public static void main(String[] args) {
        Function<Integer,Integer> fun=Demo::square;
        System.out.println(fun.apply(5));
    }
}
