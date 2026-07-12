// Given an integer n, find the no. of trailing zeros in n!

package Numbers;

import java.util.Scanner;

public class TrailingZeros {

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any number");
        int n = sc.nextInt();
        if(n<=4) System.out.println(0);
        int count=0;
        while(n>=5){
            count+=(n/5);
            n/=5;
        }

        System.out.println(count);
    }
    
}
