package Programs;

import java.util.Scanner;
public class PrimorialCalculator {

    // Function to check if a number is prime
    public static boolean isPrime(int num) {
        if (num < 2) return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
    }

    // Function to calculate primorial of a number
    public static long primorial(int n) {
        int count = 0;       // how many primes we’ve found
        int num = 2;         // number to test if prime
        long result = 1;     // running result of multiplication

        while (count < n) {
            if (isPrime(num)) {
                result *= num;  // multiply prime to result
                count++;        // we’ve found one more prime
            }
            num++;              // move to next number
        }

        return result;
    }

    // Main method for testing
    public static void main(String[] args) {
//        System.out.println(primorial(1)); // ➞ 2   (2)
//        System.out.println(primorial(2)); // ➞ 6   (2 * 3)
        System.out.println(primorial(8)); // ➞ 9699690 (2 * 3 * 5 * 7 * 11 * 13 * 17 * 19)
    }
}

//public class Primorial_Number {
//    // Online Java Compiler
//
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int num = sc.nextInt();
//        int fact = 1;
//        int count = 0;
//        for (int i = 1; i<=num ; i++) {
//
//            for (int j = 1; j <= i; j++) {
//                if (i%j== 0) {
//                    count++;
//                }
//            }
//
//            if (count == 2) {
//                fact = fact * i;
//            }
//            count=0;
//        }
//            System.out.print("priomcail  "+fact);
//
//    }
//}

//
//  import java.io.*;
//        import java.util.*;
//class Primorial
//{
//    public static void main(String args[])
//    {
//        Scanner in= new Scanner(System.in);
//        int c=0,s=1;
//        int n,i,j,p;
//        System.out.print("Enter Number: ");
//        n= in.nextInt();      // Input a Number
//        p=n;                     // copy of input number
//        for(i=1;i<=n;i++)
//        {
//            for(j=1;j<=i;j++)
//            {
//                if(i%j==0)    // checking prime number
//                {
//                    c++;
//                }
//            }
//            if(c==2)
//            {
//                s=s*i;         // Multiplying Prime numbers
//            }
//            c=0;              // Initializing c=0 to check for next prime number
//        }
//        System.out.println("Original Number : "+p);
//        System.out.println("Primorial Number : "+s);
//    }       // end of main
//}
