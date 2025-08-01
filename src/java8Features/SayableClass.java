package java8Features;

public class SayableClass {
    public static void main(String[] args) {
        Sayable s1 = (name) -> {
            return "Hello" + name;
        };
        System.out.println(s1.say("manju"));

        Sayable s2 = (name) -> {
            return "Hello" + name;
        };
        System.out.println(s2.say("sai"));
    }
}
