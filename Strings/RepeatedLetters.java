//Find word with the highest no. of repeated letters in string. Problem Statement: WAP to find a word in a given string that has the highest no. of repeated letters. If not found return -1.

package Strings;

import java.util.*;

class RepeatedLetters {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter any String:");
        String s = sc.nextLine();

        String[] arr = s.split(" ");

        int max = Integer.MIN_VALUE;
        String result = "";

        for (String ar : arr) {
            HashMap<Character, Integer> map = new HashMap<>();

            // Count frequency of each character
            for (int i = 0; i < ar.length(); i++) {
                char ch = ar.charAt(i);
                map.put(ch, map.getOrDefault(ch, 0) + 1);
            }

            // Maximum frequency in the current word
            int m = Collections.max(map.values());

            if (m > max) {
                max = m;
                result = ar;
            }
        }

        if (max > 1) {
            System.out.println("Word with highest repeated letters: " + result);
            System.out.println("Maximum repeated count: " + max);
        } else {
            System.out.println("No repeated letters found.");
        }

        sc.close();
    }
}

/**class RepeatedLetters{
    static void HighestRepeatedLetters(String str){
        int len = str.length();
        int maxWord = 0;
        int curr_maxWord = 0;

        String result = "";

        for(int left=0;left<len;){
            int right = left+1;
            while(right<left  && str.charAt(right)!=' '){
                right++;
            }

            int freq[] = new int[26];
            curr_maxWord = 0;

            for(int index=left;index<right;index++){
                freq[str.charAt(index)-'a']++;
            }


            for(int index=0;index<26;index++){
                if(freq[index]>1){
                    curr_maxWord++;
                }
            }

            if(curr_maxWord>maxWord){
                maxWord = curr_maxWord;
                result="";

                for(int j=left;j<right;j++){
                    result+=str.charAt(j);
                }


                left=right+1;
            }
        }

            if(result.equals("")){
                System.out.println("-1");

            } else{
                System.out.print("Word with the highest number of repeated letters: ");

                System.out.println(result);
            }
        }

        public static void main(String args[]){
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter any String");
            String s  = sc.nextLine();
            HighestRepeatedLetters(s);


        }
    }**/