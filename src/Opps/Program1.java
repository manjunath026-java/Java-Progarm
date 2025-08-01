package Opps;

public class Program1 {
    public int a;
    public int b;
    public void setA(int a){
        this.a=a;
    }
    public void setB(int b){
        this.b=b;
    }
    public  void add(){
        System.out.println(a+b);
    }
    public void sub(){
        System.out.println(a-b);
    }

    public static void main(String[] args) {
        Program1 pro=new Program1();
        pro.setA(2);
        pro.setB(5);
        pro.add();
        pro.sub();
    }

}
