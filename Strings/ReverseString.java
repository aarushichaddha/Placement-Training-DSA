// Reverse the given string wwithout replacing the special characters

package Strings;

import java.util.Scanner;

public class ReverseString {

    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        String symbols = "!@#$%^&*:;,.()[]{}?/|";

        char arr[] = new char[s.length()];
        arr = s.toCharArray();

        int i=0;;
        int j = arr.length-1;

        while(i<=j){
            if(symbols.contains(String.valueOf(arr[i]))){
                i++;
                continue;
            }

            if(symbols.contains(String.valueOf(arr[j]))){
                j--;
                continue;
            }

                char temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;

                i++;
                j--;

        }

        System.out.println(String.valueOf(arr));

        

    }
    
}
