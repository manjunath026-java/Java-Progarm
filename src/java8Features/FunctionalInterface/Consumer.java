package java8Features.FunctionalInterface;

public interface Consumer<T> {
    void accept(T t);
}
 class Main{
     public static void main(String[] args) {
         Consumer<Integer> loggingobject=(Integer val)->{
             if(val>10){
                 System.out.println("Logging");
             }
         };
         loggingobject.accept(11);
     }
 }