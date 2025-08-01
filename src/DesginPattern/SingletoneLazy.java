package DesginPattern;

public class SingletoneLazy {

    private static SingletoneLazy instance;
    private SingletoneLazy(){

    }
    public synchronized static SingletoneLazy getInstance(){
        if(instance==null){
            instance=new SingletoneLazy();
        }
        return instance;
    }
    public void doSomthing(){
        System.out.println("Doing somthin in lazy singleton");
    }

    public static void main(String[] args) {
        SingletoneLazy s1= SingletoneLazy.getInstance();
        s1.doSomthing();
//        SingletoneLazy s2=SingletoneLazy.getInstance();
//        s2.doSomthing();
        SingletoneLazy s2=SingletoneLazy.getInstance();
        s2.doSomthing();
//        System.out.println(s1==s2);
    }
}
