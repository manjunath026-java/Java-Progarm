package Generice;

import java.util.ArrayList;
import java.util.List;

import static java.util.Collections.swap;

public class Program1 {
    public static void main(String[] args) {
swap(5,4);

swap(6,1);
        swap("manju","as ");
        swap(false,true);
    }
    public static <T> void swap(T i, T j){
        System.out.println("Befaor swap"+i+">>>"+j);
        T temp;
        temp=i;
        i=j;
        j=temp;
        System.out.println("After swap"+i+">>"+j);
    }

}
