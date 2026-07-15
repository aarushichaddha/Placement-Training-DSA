// WAP to remove the spaces from the string.

package Arrays;

import java.util.*;


class RemoveSpaces{
    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        char arr[] = new char[s.length()];
        arr = s.toCharArray();

        StringBuilder sb = new StringBuilder();

        for(int i=0;i<arr.length;i++){

            if(arr[i]!=' '){
                sb.append(arr[i]);
            }

        }

        System.out.println(sb.toString());

        

    }
}
