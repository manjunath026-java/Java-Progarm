package java8Features.MethodRef;

import java8Features.FunctionalInterface.Consumer;

public class InstanceMehod {
    public  void msg(String message){
        System.out.println("meassge"+ message);
    }

    public static void main(String[] args) {
        InstanceMehod me=new InstanceMehod();
        Consumer<String> cons=(masg)->me.msg(masg);
        cons.accept("normal method using lamd");


        Consumer<String> cons1=me::msg;
        cons1.accept("sudin indst");
    }
}
