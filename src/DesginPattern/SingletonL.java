package DesginPattern;

public class SingletonL {

    private static volatile SingletonL instance;

    private SingletonL() {
        System.out.println("Double-Checked SingletonL instance created.");
    }

    public static SingletonL getInstance() {
        if (instance == null) { // First check (no locking)
            synchronized (SingletonL.class) {
                if (instance == null) { // Second check (with locking)
                    instance = new SingletonL();
                }
            }
        }
        return instance;
    }

    public void doSomething() {
        System.out.println("Double-Checked SingletonL is working.");
    }

    public static void main(String[] args) {
        SingletonL s1 = SingletonL.getInstance();
        s1.doSomething();

        SingletonL s2 = SingletonL.getInstance();
        System.out.println(s1 == s2); // true
    }
}
