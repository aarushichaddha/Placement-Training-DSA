//You are given a sentence as a string. You are required to reverse the words of that sentence alternatively starting from the first word.

package Strings;

import java.util.Scanner;

public class ReverseWords {

    public static String reverse(String w){
        String s="";
        for(int i = w.length()-1;i>=0;i--){
            s+=w.charAt(i);
        }

        return s;
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any string");
        String s = sc.nextLine();

        String str[] = s.split(" ");

        StringBuilder sb = new StringBuilder();

        for(int i=0;i<str.length;i++){

            if(i%2==0){
                sb.append(reverse(str[i]));
            }

            else{
                sb.append(str[i]);
            }

            sb.append(" ");

        }

        System.out.println(sb.toString());
    }
    
}


/**class ReverseWords{
    public String reverseAlternatedWords(String s){
        String arr[] = s.split(" ");

        int n = arr.length;
        for(int i=0;i<n;i+=2)
            arr[i] = rev(arr[i]);

            StringBuilder res = new StringBuilder();

            for(int i=0;i<n;i++){

                res.append(arr[i]);
                if(i<n-1){
                    res.append(" ");
                }
                return res.toString();

            }

            public String rev(String s){
                char arr[] = s.toCharArray();

                int n = s.length();
                for(int i=0;i<n/2;i++){
                    char temp = arr[i];
                    arr[i] = arr[n-i-1];
                    arr[n-i-1] = temp;
                }

                return new String(arr);
            }

        public static void main(String args[]){
            Scanner sc = new Scanner(System.in);
            String s=sc.nextLine();
            ReverseWords obj = new ReverseWords();
            String str=obj.reverseAlternatedWords(s);
            System.out.println(str);
        }
    }**/


