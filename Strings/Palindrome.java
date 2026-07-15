// Jarvis is weak in computing Palindrome for Alphanumeric characters. While Ironman  is busy fighting Thanos, he needs to activiate sonic punch but Jarvis is stuck in computing palindromes. You are given a string S containing alphanumeric characters. Find out whether the string is a palindrome or not.. If you are unable to solve it then it may result in the death of Iron Man.

package Strings;

import java.util.*;

public class Palindrome {

    public static void main(String args[]){

    Scanner sc = new Scanner(System.in);
    String s = sc.nextLine();
    String symbols = "!@#$%^&*(){}:;[],.? ''";

   char arr[] = new char[s.length()];
   arr=s.toCharArray();
   StringBuilder sb = new StringBuilder();


   for(int i=0;i<arr.length;i++){

    if(!symbols.contains(String.valueOf(arr[i]))){
        sb.append(arr[i]);

    }
    
   }

   String original = sb.toString();
   String reversed = sb.reverse().toString();

   if(original.equalsIgnoreCase(reversed)){
    System.out.println("YES");
   }

   else{
    System.out.println("NO");
   }

}



    
}
