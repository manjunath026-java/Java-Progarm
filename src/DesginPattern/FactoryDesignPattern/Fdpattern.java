package DesginPattern.FactoryDesignPattern;


// when u what to create all object and business logic at one palce
public class Fdpattern {
    public static void main(String[] args) {
   ShapeFactory s=new ShapeFactory();
   Shape s1=s.getShape("Circle");
   s1.draw();
   Shape s2=s.getShape("Rectangle");
   s2.draw();
    }
}
