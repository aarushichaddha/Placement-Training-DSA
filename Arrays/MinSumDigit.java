// Minimum sum of two numbers formed from digits of an array. Given an array of digits(value are from 0 to 9), find the minimum possible sum of two numbers formed from digits of the digits of the array. All digits of given array must be used to form the two numbers.


package Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class MinSumDigit {

    static int minSum(int arr[], int n){
        Arrays.sort(arr);

        int num1=0;
        int num2=0;

        for(int i=0;i<n;i++){
            if(i%2==0){
                num1 = num1 * 10 + arr[i]; 
            }

            else{
                num2 = num2 * 10 + arr[i];
            }

        }

        return num1 + num2;
    }
    
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int arr[] = new int[n];

        for(int x=0;x<n;x++){
            arr[x] = sc.nextInt();
        }

        System.out.println("The required sum is : " + minSum(arr, n));
    }


}
