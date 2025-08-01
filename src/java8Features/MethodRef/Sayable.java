package java8Features.MethodRef;
interface Sayable{
//    void say();
    void getSay(String msg);
    class Message{
        Message(String msg){
            System.out.println(msg);
        }
    }
    }
