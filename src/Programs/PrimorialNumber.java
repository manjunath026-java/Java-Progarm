package Programs;

public class PrimorialNumber {
public static boolean isPrime(int num){
    if(num<2){
        return false;
    }
    for(int i=2; i<=Math.sqrt(num); i++){
        if(num%i==0){
            return false;
        }

    }
    return true;

}
public static long primorial(int n){
    int count=0;
    int num=2;
    int res=1;
    while(count<n){
        if(isPrime(num)){
            res*=num;
            count++;
        }
        num++;
    }
    return res;
}

    public static void main(String[] args) {
        PrimorialNumber p=new PrimorialNumber();
        System.out.println(primorial(10));
    }
}
