// Yor're given a String where multiple characters are repeated consecutively. You're supposed to reduce the size of this string using mathematical logic as given below:
// abbccc
// ab2c3

package Numbers;

import java.util.Scanner;

public class ReduceSize {

    public static String compress(String str){
        StringBuilder ans = new StringBuilder();

        int i=0;

        while(i<str.length()){
            char ch = str.charAt(i);
            int count=0;

            while(i<str.length() && str.charAt(i)==ch){
                count++;
                i++;
            }

            ans.append(ch);

            if(count>1){
                ans.append(count);

            }
        }

        return ans.toString();
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any String");
        String s = sc.nextLine();

        System.out.println(compress(s));
    }
    
}
