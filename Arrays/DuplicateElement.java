// Duplicate element return true otherwise return false.

package Arrays;
import java.util.*;
class DuplicateElement{
    public static boolean dupli(int arr[]){
        Set<Integer> s=new HashSet<>();
        for(int i=0;i<arr.length;i++){
            if(!s.add(arr[i]))
                return true;
        }
        return false;
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Array Size?");
        int n = sc.nextInt();
        int arr[] = new int[n];

        System.out.println("Array elements");

        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

    boolean res = dupli(arr);
    System.out.println(res);
    }
}