package Arrays;

//Min Max element in an array with minimum no. of comparison

import java.util.*;
public class MinMax{
    static class Pair{
        int min;
        int max;
    }

    static Pair maxmin(int arr[], int n){
        Pair mm = new Pair();
        int i;
        if(n==1){
            mm.max = arr[0];
            mm.min = arr[0];
            return mm;
        }

        if(arr[0]>arr[1]){
            mm.max=arr[0];
            mm.min=arr[1];
        }

        else{
            mm.max=arr[1];
            mm.min = arr[0];
        }

        for(i=2;i<n;i++){
            if(arr[i]>mm.max){
                mm.max = arr[i];
            }

            else if (arr[i]<mm.min){
                mm.min = arr[i];
            }
        }

        return mm;
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size");
        int size = sc.nextInt();

        int arr[] = new int[size];

        for(int i=0;i<size;i++){
            arr[i] = sc.nextInt();
        }

         Pair result = maxmin(arr, size);

        System.out.println("Minimum element = " + result.min);
        System.out.println("Maximum element = " + result.max);

    }
}


