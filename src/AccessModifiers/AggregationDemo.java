package AccessModifiers;

public class AggregationDemo {
    public static void main(String[] args) {
        Address addd=new Address(2,"ban","kar","indsia");
        StudentClass sc=new StudentClass("manjju",99,addd);
        System.out.println(sc.studentName);
        System.out.println(sc.rollNo);
        System.out.println(sc.add);
        System.out.println(sc.add.streetNo);
        System.out.println(sc.add.city);
        System.out.println(sc.add.state);
        System.out.println(sc.add.country);



    }
}
