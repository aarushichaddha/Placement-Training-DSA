// You are given a string S contating several space-separated words. You need to reverse the order of appearance of the words.


package Strings;

import java.util.*;

public class ReverseOrderWords {

    public static void main(String aargs[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any string");
        String s = sc.nextLine();

        String arr[] = s.split(" ");
        StringBuilder sb = new StringBuilder();

        for(int i=arr.length-1;i>=0;i--){

            sb.append(arr[i]);
            if(i>0){
                sb.append(" ");
            }

        }

        System.out.println(sb.toString());

    }
    
}
