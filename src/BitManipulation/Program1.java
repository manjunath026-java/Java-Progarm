package BitManipulation;

public class Program1 {
    public String converter(int n) {
        String res = "";
        while (n != 0) {
            if (n % 2 == 1) {
                res += "1";
            } else {
                res += "0";
            }
            n = n / 2;
        }
        return res;

    }
    public static void main(String[] args) {
int n=13;
Program1 p=new Program1();
String rev=p.converter(n);
        String normalBinary = new StringBuilder(rev).reverse().toString();
        System.out.println(normalBinary);
    }
}
