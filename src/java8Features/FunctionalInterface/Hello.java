package java8Features.FunctionalInterface;

public class Hello{
    public static void main(String[] args) {
        Supplier isEven = () -> {
            return "THIS IS A EVEN DATA I ";
        };
        System.out.println(isEven.get());
    }

    
}
