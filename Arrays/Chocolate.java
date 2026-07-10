// Write a Java program to solve the Chocolate Distribution Problem. You are given an array of integers where each element represents the number of chocolates in a packet and an integer m representing the number of students. Each student must receive exactly one packet of chocolates. Distribute the packets such that the difference between the maximum and minimum number of chocolates received by the students is as small as possible. Return the minimum possible difference. If the number of students is greater than the number of packets, return -1.

package Arrays;

import java.util.Arrays;
import java.util.*;

public class Chocolate {

    public static int sol(int arr[], int n, int m){
        if(n==0 || m==0){
            return 0;
        }
        if(n<m){
            return -1;
        }

        Arrays.sort(arr);
        int res=Integer.MAX_VALUE;
        for(int i=0;i+m-1<n;i++){
            int diff = arr[i+m-1]-arr[i];
            if(diff<res){
                res=diff;            }
        }

        return res;
    }

    public static void main(String args[]){
        Scanner sc  = new Scanner(System.in);
        System.out.println("No. of packets");
        int n = sc.nextInt();
        int arr[] = new int[n];

        System.out.println("No. of Chocolate in each packets");

        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter no. of students");
        int m = sc.nextInt();

    int res = sol(arr,n,m);
    System.out.println(res);
        
    }
    
}
