// Arun is studying in the eighth grade, and he is working on somee tasks to find the sequence. In the sequence, thee nth term is equal to the number of times n appear in the sequence. For example: If the input is 5, then the output will be 1 2 2 3 3 Since the first term is 1 there is no change; the second term  is 2, so 2 appears twice, and the third term is 2, so 3 appears twice.


package Dynamic_Programming;

import java.util.Scanner;

public class Sequence01 {
    
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int dp[] = new int[n+1];

        dp[1]=1;

        for(int i=2;i<=n;i++){
            dp[i] = 1 + dp[i - dp[dp[i - 1]]];
        }

        for(int i=1;i<=n;i++){
            System.out.print(dp[i] + " ");
        }
        

    }
}

