public class SecondLargestElement {
    public int Soluction (int[] arr){
        int lar=Integer.MIN_VALUE;
        System.out.println("larest number"+lar);
        int secLar=Integer.MIN_VALUE;
        System.out.println("Seclarest number"+secLar);

            for(int num :arr){
                if(num>lar){
                    secLar=lar;
                    System.out.println("seclarest number"+secLar);
                    lar=num;
                }if(num<lar && num>secLar){
                    secLar=num;
                    System.out.println("seclarest number"+secLar);
                }
            }if (secLar == Integer.MIN_VALUE) {
            System.out.println("seclarest number"+secLar);

            return -1;}
            else {
            return secLar;
        }


    }
    public static void main(String[] args) {
        int [] arr={8,8,7,6,5};
        SecondLargestElement se=new SecondLargestElement();
        System.out.println(se.Soluction(arr));
    }
}
