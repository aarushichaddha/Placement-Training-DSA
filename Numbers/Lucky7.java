// WAF called lucky_sevens which takes an array of integers and returns true if any consecutive elements sum to 7.

package Numbers;

import java.util.Scanner;

public class Lucky7 {

    private static boolean lucky_sevens(int arr[]){
        for(int i=0;i<=arr.length-3;i++){
            if((arr[i] + arr[i+1] + arr[i+2]) == 7 ){
                return true;
            }

        } 
        
        return false;
    }
    
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int arr[] = new int[n];

        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        System.out.println(lucky_sevens(arr));


    }
}
