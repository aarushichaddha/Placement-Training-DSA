// Given a sorted array A of size N. Find number of elements which are less than or equal to B.
// Time complexity : O(log N)

package Arrays;
import java.util.*;

class LessThanOrEqualToB{

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int arr[] = new int[n];

        for(int x=0;x<n;x++){
            arr[x] = sc.nextInt();
        }

        int B = sc.nextInt();

        System.out.println("Count = " + binarySearch(arr, B) );


    }

    public static int binarySearch(int arr[], int B){
        int start=0;
        int end = arr.length-1;
        int ans=-1;
        while(start<=end){
            int mid = start + (end-start)/2;

            if(arr[mid]<=B){
                ans = mid;
                start=mid+1;
            }

            else{
                end = mid-1;
            }

        }

        return ans+1;

    }

}