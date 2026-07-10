// Permute two arrays such that sum of evey pair is greater or equal to K. Given two arrays of equal size n and integer k. The task is to permute both arrays such that sum of their corresponding elements is greater than or equal to k i.r a[i] + b[i] >=k. the tsak is print "Yes " if any such permutation exists, otherwise print "No". 


package Arrays;

import java.util.Arrays;
import java.util.Collections;

public class Permute {

    static boolean isPossible(Integer a[], int b[], int n, int k){
        Arrays.sort(a, Collections.reverseOrder());

        Arrays.sort(b);

        for(int i=0;i<n;i++){
            if(a[i] + b[i] <k)
                return false;
        }
        
        return true;
    }

    public static void main(String args[]){
        Integer a[] = {2,1,3};
        int b[] = {7,8,9};

        int k=10;

        int n = a.length;
        if(isPossible(a, b, n, k)){
            System.out.println("Yes");
        }
        else{
            System.out.println("No");
        }
    }

    
}
