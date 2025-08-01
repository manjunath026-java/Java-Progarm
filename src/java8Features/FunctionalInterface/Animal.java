package java8Features.FunctionalInterface;

public interface Animal {
    public void specialCabilites();

    default public void special() {

    }
    default void sayHello() {
        System.out.println("Hello");
    }
    static void staticMethod(){
        System.out.println("This static method of inteface");
    }
}
