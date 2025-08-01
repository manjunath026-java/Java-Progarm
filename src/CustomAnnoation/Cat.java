package CustomAnnoation;
@Verfiythe
public class Cat {
    String name;
    int age;
    public Cat(String name){
        this.name=name;
    }
    @RunImmeditely(times = 3)
    public void eat(){
        System.out.println("Cat is eating food");
    }
    public void mewo(){
        System.out.println("Cat is memo the sound");
    }
}
