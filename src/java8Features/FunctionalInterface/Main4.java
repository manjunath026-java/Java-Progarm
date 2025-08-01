package java8Features.FunctionalInterface;

class Main4{
    public static void main(String[] args) {
        Predicate<Integer> p=(Integer val)->{
            if(val%2==0){
                return true;
            }else{
                return false;
            }
        };
        System.out.println(p.test(20));
    }
}