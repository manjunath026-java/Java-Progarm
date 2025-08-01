package java8Features;

public class LamdbaAddable {
    public static void main(String[] args) {
//        addable a=
        addable c=(a,b)->(a*b);
        System.out.println(c.add(200,2));

        System.out.println(c.add(10, 20));
//        addable c=(a,b)->(a+b);
//            System.out.println(c.add(10,200));

    }
}
