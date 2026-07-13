// Write a Java program that reads a string containing lowercase English letters and the wildcard character '?'. Determine whether the string is valid according to the following conditions: it must not contain more than five consecutive vowels or more than three consecutive consonants. The vowels are a, e, i, o, and u. The wildcard character '?' can represent either a vowel or a consonant, so it should be considered while counting both consecutive vowels and consecutive consonants. If at any point the string contains more than five consecutive vowels or more than three consecutive consonants, print false; otherwise, print true.


package Strings;

import java.util.Scanner;

public class VowelConsonants {

    public static boolean check(String s){
        int vowels=0;
        int consonants=0;

        for(int i=0;i<s.length();i++){
            char curr=s.charAt(i);

            if(isVowel(curr)){
                vowels++;
                consonants=0;
            }

            else if(curr=='?'){
                vowels++;
                consonants++;
            }

            else{
                vowels=0;
                consonants++;
            }

            if(vowels>5||consonants>3)
                return false;
        }
        return true;
    }

    public static boolean isVowel(char ch){
        if(ch=='a' || ch=='e' || ch=='i'|| ch=='o' || ch=='u')
            return true;
        else
            return false;
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any String");
        String s = sc.nextLine();

        boolean res=check(s);
        System.out.println(res);
    }
    
}
