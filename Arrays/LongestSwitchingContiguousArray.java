// You are given an array arr. You have to fnd the length of the longet switching contiguous subarray. An array is called switching if all the elements at the even indices are equal and all elements at odd indices are equal.


package Arrays;

import java.util.Scanner;

public class LongestSwitchingContiguousArray {

    public static int LongestLength(char arr[]){

        int n = arr.length;
        if(n<=2) return n;

        int maxLen = 2;
        int currLen = 2;


        for(int i=2;i<n;i++){

            if(arr[i]==arr[i-2]){
                currLen++;
            }

            else{
                currLen=2;
            }

            maxLen = Math.max(maxLen, currLen);

        }

        return maxLen;

    }




    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        char arr[] = new char[n];

        for(int x=0;x<n;x++){
            arr[x] = sc.next().charAt(0);
        }

        System.out.println("Longest Length = " + LongestLength(arr));
    }
}
