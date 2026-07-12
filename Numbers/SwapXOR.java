// Swap Two Numbers using XOR

// Swap given two numbers a & b and print them . (Try to do it without a temporary variable.) and return it.

// 1^0=1
// 1^1=0
// 0^0=0
// 0^1=1


package Numbers;

import java.util.List;
import java.util.Scanner;

public class SwapXOR {

    static List<Integer> get(int a, int b){
        a=a^b;
        b=a^b;
        a=a^b;

        var x = List.of(a,b);
        return x;
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        int a  = sc.nextInt();

        int b = sc.nextInt();

        List<Integer> ans = get(a,b);
        System.out.println(ans.get(0) + " "+ans.get(1));


    }
    
}
