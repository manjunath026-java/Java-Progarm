package CustomAnnoation;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class AppMain {
    public static void main(String[] args) throws InvocationTargetException, IllegalAccessException {


        Cat myCat = new Cat("MANJU");

       if( myCat.getClass().isAnnotationPresent(Verfiythe.class)){
           System.out.println("This annotaion is very import");
       }else{
           System.out.println("thia annoataion is not important" +
                   "");
       }
       for(Method method: myCat.getClass().getDeclaredMethods()){
           if(method.isAnnotationPresent(RunImmeditely.class)){
               RunImmeditely anntation=method.getAnnotation(RunImmeditely.class);
               for(int i=0; i<anntation.times(); i++){
                   method.invoke(myCat);
               }
           }
       }
    }
}