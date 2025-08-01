package java8Features.FunctionalInterface;

public class Main3{
    public static void main(String[] args) {
        Function<Integer,String> it=(Integer val)->{
            String output=val.toString();
            return output;
        };
        System.out.println(Integer.toString(54));
    }
}
